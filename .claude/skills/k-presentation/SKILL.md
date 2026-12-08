---
name: k-presentation
description: Reglas de la capa de presentación REST con Spring (controller, DTO, mapper, manejador de errores y filtro). Úsala cuando crees o modifiques endpoints, controllers, requests, responses, códigos de estado, errores, filtros, autenticación o permisos de la API.
---

# Presentación

## Paquetes y nombres

La skill se llama `presentation`; el paquete, `es.cesguiro.bookstore.controller`:

- `BookController`, `DistributorBookController`, `AuthController`, `UserController` y `GlobalExceptionHandler`.
- `dto`: records `BookCreateRequest(isbn, title, synopsis, pageCount, publicationDate, basePrice,
  discountPercentage, Long publisherId, List<Long> authorIds)`, `BookUpdateRequest` (igual, sin `isbn`),
  `BookResponse(isbn, title, synopsis, pageCount, publicationDate, price, String publisher, List<String> authors,
  AvailabilityResponse availability)`, `AvailabilityResponse(int units, int deliveryDays)`,
  `NewReleaseRequest` (como `BookCreateRequest`, sin `discountPercentage`),
  `BookSummaryResponse(isbn, title, List<String> authors)`,
  `PageResponse<T>(content, page, size, totalElements, totalPages)` y `ApiError(int status, String message,
  Instant timestamp)`. En las peticiones, `pageCount` y `discountPercentage` son `int`.
- `mapper`: `BookMapper`, estático: `toDomain(BookCreateRequest)`, `toDomain(String isbn, BookUpdateRequest)`,
  `toResponse(Book)`, `toResponse(Book, Optional<Availability>)`, `toSummaryResponse` y `toPageResponse`; y
  `NewReleaseMapper.toDomain(NewReleaseRequest)`, con descuento 0. Cada mapper es independiente: no usa métodos
  del otro.
- `filter`: `AuditLogFilter`, `ApiKeyFilter`, `AuthenticationFilter`, `AuthorizationFilter` (todos
  `OncePerRequestFilter` y `@Component`), `ErrorWriter` y la interfaz `AuthenticationResolver`
  (`Optional<UserPrincipal> resolve(HttpServletRequest)`), implementada en `filter.impl` por
  `BearerAuthenticationResolver`, que lee `Authorization: Bearer <token>` y llama a `AuthService.authenticate`.
- Para la autenticación: records `LoginRequest(username, password)`, `RefreshRequest(refreshToken)` y
  `TokenResponse(accessToken, refreshToken)`, y `AuthMapper.toResponse(TokenPair)`.
- Para los usuarios: record `UserResponse(long id, String username, Role role)`, sin `passwordHash`, y
  `UserMapper.toResponse(User)`.
- `es.cesguiro.bookstore.config.AppConfig` (`@Configuration`) declara el `@Bean Clock` y el
  `@Bean RestClient distributorRestClient(RestClient.Builder, @Value("${app.distributor.url}") String,
  @Value("${app.distributor.api-key}") String)`, que envía la clave en `X-API-Key` en todas las peticiones, y el
  `@Bean PasswordEncoder` (`BCryptPasswordEncoder`).

## Cuándo crear un controller nuevo

Cuando quien llama es otro cliente (otra aplicación) que necesita datos u operaciones distintos, cuyo contrato debe
poder cambiar sin afectar al front o que tendrá otra seguridad. Lleva sus DTO y su mapper, pero **usa el mismo
service**: las reglas no se duplican. Si web y móvil consumen exactamente lo mismo, el controller es el mismo.

## Reglas de negocio

Aquí no hay reglas de negocio. El controller no contiene ningún `if` sobre los datos del libro: ni descuentos, ni
ISBN, ni campos obligatorios. La única comprobación es la forma de la paginación (`page >= 0`, `size >= 1`):
si no, `ResponseStatusException` con `400`. `page` vale 0 por defecto.

## Reglas de dependencia (DIP)

- De `domain`, el controller usa los servicios (`BookService`), el modelo y las excepciones. **Nunca** una
  interfaz de repositorio.
- De `auth`, los filtros usan `Role`, `UserPrincipal` y `SecurityContextHolder`; los controllers no leen el principal.
- Nada de `persistence`.

## DTO y mappers

- Entran y salen DTO, nunca el modelo ni las entidades. No existe `Response<T>`.
- `BookResponse` no lleva `id`, precio base ni descuento; lleva el precio ya calculado.
- `toDomain` crea el libro con `id` 0. Sin `publisherId`, la editorial es `null`; sin `authorIds`, la lista está
  vacía: `Book` los rechaza con su mensaje.

| Operación (`/api/v1/books`) | Éxito |
|---|---|
| `GET ?title=&page=&size=` (`size` por defecto: `app.books.page-size`) | `200` con `PageResponse<BookSummaryResponse>` |
| `GET /{isbn}` | `200` con `BookResponse` |
| `POST` | `201` + `Location` + `BookResponse` |
| `PUT /{isbn}` | `200` con `BookResponse` |
| `DELETE /{isbn}` | `204` |

- `GET /{isbn}` busca primero el libro (si no existe, `404` sin preguntar fuera) y después
  `bookService.findAvailability`. Sin disponibilidad, `availability` es `null`. El listado, el alta y la
  modificación no la consultan.

| Operación (`/api/distributor/v1/books`, `DistributorBookController`) | Éxito |
|---|---|
| `POST` | `201` sin cuerpo, con `Location` a `/api/v1/books/{isbn}` |

## Filtros y seguridad

| Orden | Filtro | Qué hace |
|---|---|---|
| 1 | `AuditLogFilter` | Registra también las peticiones rechazadas |
| 2 | `ApiKeyFilter` | Solo en `/api/distributor/`: compara `X-API-Key` con `app.api-key` usando `MessageDigest.isEqual`; `401` «Invalid API key». Si la clave configurada está vacía, la aplicación no arranca |
| 2 | `AuthenticationFilter` | Pide el principal al `AuthenticationResolver` (no lee la credencial); sin token válido, `401` «Authentication required» con `WWW-Authenticate: Bearer`. Guarda el `UserPrincipal` con `SecurityContextHolder.setPrincipal` y lo borra con `clear()` en un `finally`: el hilo se reutiliza |
| 3 | `AuthorizationFilter` | Si hay principal y no es `ADMIN`, `403` «Access denied», salvo en `GET /api/v1/users/me`, que puede usar cualquier usuario autenticado. Las reglas van en un método `isAllowed(request, role)` |

- Sin token: `GET /api/v1/books` y `GET /api/v1/books/{isbn}`, `/api/v1/auth/**` y `/api/distributor/**`. Se
  enumera lo público: todo lo demás exige token.
- Las rutas se comparan con `getServletPath()`, **nunca** con `getRequestURI()`.
- El rol sale del token, nunca de un dato que envíe el cliente.
- La identidad se lee de `SecurityContextHolder.getPrincipal()` (en los filtros y en los services), nunca de un atributo de la petición. En las
  variables y parámetros se llama `principal`, no `user`.
- `ErrorWriter(JsonMapper, Clock)` escribe el `ApiError` desde los filtros (`GlobalExceptionHandler` no los ve).

| Operación (`/api/v1/auth`) | Éxito |
|---|---|
| `POST /login`, `POST /refresh` | `200` con `TokenResponse` |
| `POST /logout` | `204` |

| Operación (`/api/v1/users`, `UserController`) | Éxito |
|---|---|
| `GET /me` | `200` con `UserResponse` del usuario que hace la petición |

`/users/me` no va bajo `/api/v1/auth/`, porque ese prefijo no pide token.

## Errores

- El controller no tiene `try-catch`.
- `GlobalExceptionHandler` (`@RestControllerAdvice`) **extiende `ResponseEntityExceptionHandler`**, sobrescribe
  `handleExceptionInternal` para responder con `ApiError` y usa el `Clock`.
- `ResourceNotFoundException` → `404`; `BusinessException` → `422`; `InvalidCredentialsException` e
  `InvalidTokenException` → `401`; cualquier otra → `500` con mensaje genérico y
  la traza solo en el log.

## Inyección de dependencias

Un solo constructor por clase, atributos `final`, sin `@Autowired`.

## Ejemplo mínimo

```java
@PostMapping
public ResponseEntity<BookResponse> create(@RequestBody BookCreateRequest request) {
    Book created = bookService.create(BookMapper.toDomain(request));
    URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{isbn}").build(created.getIsbn());
    return ResponseEntity.created(location).body(BookMapper.toResponse(created));
}
```

## Errores a evitar

- Importar entidades, DAO o repositorios.
- Responder `200` con un error dentro, o enviar trazas al cliente.
- `@ResponseStatus` en las excepciones del dominio: el estado lo decide esta capa.
