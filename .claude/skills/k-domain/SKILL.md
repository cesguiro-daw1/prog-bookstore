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

## Reglas de negocio

En el constructor de `Book` (se comprueban mirando solo el objeto), con `BusinessException`:

- ISBN, título, precio base y editorial obligatorios (los textos, tampoco en blanco).
- El ISBN tiene 13 dígitos sin guiones y la suma de sus dígitos, multiplicados por 1 y 3 alternativamente, es
  múltiplo de 10.
- Descuento entre 0 y 50 %, ambos incluidos.
- Al menos un autor, sin `id` repetidos.

`getPrice()` calcula `basePrice * (100 - discountPercentage) / 100` con 2 decimales y `RoundingMode.HALF_UP`.
El precio no se guarda.

En `BookServiceImpl` (exigen consultar datos):

- `create`: el ISBN no puede existir ya; la editorial y todos los autores deben existir. Si no, `BusinessException`.
  Guarda el libro con las relaciones completas.
- `update`: el libro debe existir (`ResourceNotFoundException`); editorial y autores, como en `create`.
- `delete`: el libro debe existir (`ResourceNotFoundException`).
- `findByIsbn`: si no existe, `ResourceNotFoundException` con el ISBN en el mensaje.

## Datos no imprescindibles

Cuando falla un dato sin el que la operación sigue teniendo sentido (la disponibilidad, que da otra aplicación),
**decide el service**: captura `DistributorException`, escribe un `warn` en el log con la excepción y devuelve
`Optional.empty()`. La excepción no llega al controller. Si el dato fuera imprescindible, no se capturaría.

## Reglas de dependencia (DIP)

- `domain` solo importa del JDK y de `domain`. Única excepción, `BookServiceImpl`: la anotación `@Service` y el
  `Logger` de SLF4J.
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
