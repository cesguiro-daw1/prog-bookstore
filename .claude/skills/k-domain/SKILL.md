---
name: k-domain
description: Reglas de la capa de dominio (modelo, excepciones, servicios e interfaces de repositorio). Úsala cuando crees o modifiques clases del dominio, reglas de negocio, servicios o interfaces de repositorio.
---

# Dominio

## Paquetes y nombres

Todo cuelga de `es.cesguiro.bookstore.domain`:

- `model`: `Book`, `Author`, `Publisher` (clases, atributos `private final`, getters `getXxx()`, `toString()`,
  ningún setter) y el record `Page<T>(List<T> content, int page, int size, long totalElements)` con
  `int totalPages()` (`Math.ceilDiv`), y el record `Availability(int units, int deliveryDays)`.
- `exception`: `BusinessException` y `ResourceNotFoundException`, extienden `RuntimeException` y reciben el
  mensaje en el constructor. `DistributorException(Throwable cause)`, también `RuntimeException`, con el mensaje
  «No se ha podido consultar a la distribuidora».
- `repository`: `BookRepository` (`Page<Book> findPage(String title, int page, int size)`,
  `Optional<Book> findByIsbn(String)`, `Book create(Book)`, `Book update(Book)`, `void delete(String isbn)`),
  `PublisherRepository` y `AuthorRepository` (`findById(long)`, con `Optional`) y `AvailabilityRepository`
  (`Optional<Availability> findByIsbn(String)`).
- `service`: `BookService`, con las mismas operaciones que el repositorio, pero `Book findByIsbn(String)`, y
  `Optional<Availability> findAvailability(String isbn)`.
- `service.impl`: `BookServiceImpl`.

## Modelo

- `Publisher(long id, String name)` y `Publisher(long id)`.
- `Author(long id, String name, String nationality, String biography)` y `Author(long id)`.
- `Book(long id, String isbn, String title, String synopsis, int pageCount, LocalDate publicationDate,
  BigDecimal basePrice, int discountPercentage, Publisher publisher, List<Author> authors)`, en ese orden.
- `Book.withRelations(Publisher, List<Author>)` devuelve una copia con la editorial y los autores completos.
- `authors` se guarda con `List.copyOf`.

## Autenticación

La identidad de la petición no es del dominio: está en `es.cesguiro.bookstore.auth`, que no depende de nada.

- `Role` (`ADMIN`, `USER`).
- Record `UserPrincipal(long userId, Role role) implements java.security.Principal`: quién hace la petición, solo
  con los datos de `User` necesarios para identificarlo y decidir permisos. `getName()` devuelve el `userId` como
  texto.
- `SecurityContextHolder`, `final`, estática, con un `ThreadLocal<UserPrincipal>`: `setPrincipal(UserPrincipal)`,
  `Optional<UserPrincipal> getPrincipal()` y `clear()`.

En `domain`:

- `model`: `User(long id, String username, String passwordHash, Role role)` (clase, como `Book`: atributos
  `private final`, getters y un `toString()` **sin** `passwordHash`), `TokenType` (`ACCESS`, `REFRESH`), record `AuthToken(String hash, TokenType type, String familyId, long userId,
  Instant expiresAt, boolean consumed)` con `consume()` (copia consumida).
- `dto`: record `TokenPair(String accessToken, String refreshToken)`.
- `security`: `Tokens`, estática: `generate()` (32 bytes de `SecureRandom` en Base64 URL sin relleno) y
  `hash(String)` (SHA-256 en hexadecimal).
- `exception`: `InvalidCredentialsException` e `InvalidTokenException`, sin parámetros y con su mensaje.
- `repository`: `UserRepository` (`findById(long)`, `findByUsername(String)`, con `Optional`) y `TokenRepository`
  (`void save(AuthToken)`, `Optional<AuthToken> findByHash(String)`, `void deleteByFamily(String)`).
- `service`: `AuthService`: `TokenPair login(String username, String password)`, `TokenPair refresh(String)`,
  `void logout(String)` y `Optional<UserPrincipal> authenticate(String accessToken)`. `UserService`:
  `User findCurrent()`.

`UserServiceImpl(UserRepository)`: `findCurrent` lee el `userId` de `SecurityContextHolder.getPrincipal()` y lanza
`ResourceNotFoundException` si ese usuario no existe.

`AuthServiceImpl(UserRepository, TokenRepository, PasswordEncoder, Clock, @Value("${app.auth.access-ttl}")
Duration, @Value("${app.auth.refresh-ttl}") Duration)`:

- `login`: `null` o credenciales erróneas → `InvalidCredentialsException`, igual exista o no el usuario y **en el
  mismo tiempo**: si no existe, compara con un hash de relleno generado en el constructor. Cada login abre una
  familia (`UUID`).
- `refresh` y `logout` son `synchronized` y solo aceptan un refresh token sin caducar. Cada refresh token sirve una
  vez (se guarda consumido y se emite otro par de la misma familia). Si llega consumido: `warn`, borrar la familia
  e `InvalidTokenException`. `logout` borra la familia.
- `authenticate`: solo tokens de acceso sin caducar.
- Un token caduca en el instante `expiresAt`, medido con el `Clock`.

## Secretos

Contraseñas y tokens **nunca se guardan ni se registran en claro**: de la contraseña, el hash BCrypt
(`PasswordEncoder`); del token, `Tokens.hash`. Tampoco van al log las API Keys ni la cabecera `Authorization`.

## Permisos

Los que dependen del rol y la ruta los deciden los filtros. Los que dependen **de los datos** («cada usuario solo
ve sus pedidos») son reglas de negocio: van en el service, que obtiene quién inició la
operación con `SecurityContextHolder.getPrincipal()`, sin recibirlo como parámetro. Quien la inicia (un filtro, una
tarea programada, un test) pone el principal y lo borra al terminar. Para comprobar el rol no se consulta la base de datos: ya está en el principal.

## Reglas de negocio

En el constructor de `Book` (se comprueban mirando solo el objeto), con `BusinessException`:

- ISBN, título, precio base y editorial obligatorios (los textos, tampoco en blanco).
- Precio base entre 0 y 10000, ambos incluidos, con 2 decimales como máximo (`scale() <= 2`): un `BigDecimal`
  enorme llega en pocos bytes y agota la memoria al mostrarlo.
- Número de páginas positivo.
- El ISBN tiene 13 dígitos sin guiones y la suma de sus dígitos, multiplicados por 1 y 3 alternativamente, es
  múltiplo de 10.
- Descuento entre 0 y 50 %, ambos incluidos.
- Al menos un autor, sin `id` repetidos.

`getPrice()` calcula `basePrice * (100 - discountPercentage) / 100` con 2 decimales y `RoundingMode.HALF_UP`.
El precio no se guarda.

En `BookServiceImpl` (exigen consultar datos):

- `create` es `synchronized` (dos altas simultáneas no pueden repetir ISBN): el ISBN no puede existir ya; la editorial y todos los autores deben existir. Si no, `BusinessException`.
  Guarda el libro con las relaciones completas.
- `update`: el libro debe existir (`ResourceNotFoundException`); editorial y autores, como en `create`.
- `delete`: el libro debe existir (`ResourceNotFoundException`).
- `findByIsbn`: si no existe, `ResourceNotFoundException` con el ISBN en el mensaje.

## Datos no imprescindibles

Cuando falla un dato sin el que la operación sigue teniendo sentido (la disponibilidad, que da otra aplicación),
**decide el service**: captura `DistributorException`, escribe un `warn` en el log con la excepción y devuelve
`Optional.empty()`. La excepción no llega al controller. Si el dato fuera imprescindible, no se capturaría.

## Reglas de dependencia (DIP)

- `domain` solo importa del JDK, de `domain` y de `auth`. Excepciones, solo en `service.impl`: `@Service`, `@Value`, el
  `Logger` de SLF4J y el `PasswordEncoder` de `spring-security-crypto`.
- Ninguna otra anotación ni clase de Spring (nada de `@ResponseStatus` en las excepciones).
- Las interfaces de repositorio son del dominio; las implementa `persistence`.

## DTO y mappers

En `domain` no hay DTO, entidades ni mappers: solo entra y sale el modelo.

## Inyección de dependencias

`@Service` en `BookServiceImpl(BookRepository, PublisherRepository, AuthorRepository, AvailabilityRepository)`, atributos `final`. Un solo
constructor, sin `@Autowired` y sin `new` de implementaciones: ensambla Spring.

## Ejemplo mínimo

```java
@Override
public Book findByIsbn(String isbn) {
    return bookRepository.findByIsbn(isbn)
            .orElseThrow(() -> new ResourceNotFoundException("No existe ningún libro con el ISBN " + isbn));
}
```

## Errores a evitar

- Importar algo de `persistence` o de `controller`.
- Repetir en el service una regla que ya comprueba el constructor de `Book`.
- Devolver `null` en lugar de `Optional` o de lanzar la excepción.
- Imprimir por pantalla.
