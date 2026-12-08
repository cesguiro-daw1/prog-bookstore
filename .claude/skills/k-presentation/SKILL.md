---
name: k-presentation
description: Reglas de la capa de presentación REST con Spring (controller, DTO, mapper, manejador de errores y filtro). Úsala cuando crees o modifiques endpoints, controllers, requests, responses, códigos de estado o errores de la API.
---

# Presentación

## Paquetes y nombres

La skill se llama `presentation`; el paquete, `es.cesguiro.bookstore.controller`:

- `BookController` y `GlobalExceptionHandler`.
- `dto`: records `BookCreateRequest(isbn, title, synopsis, pageCount, publicationDate, basePrice,
  discountPercentage, Long publisherId, List<Long> authorIds)`, `BookUpdateRequest` (igual, sin `isbn`),
  `BookResponse(isbn, title, synopsis, pageCount, publicationDate, price, String publisher, List<String> authors)`,
  `BookSummaryResponse(isbn, title, List<String> authors)`,
  `PageResponse<T>(content, page, size, totalElements, totalPages)` y `ApiError(int status, String message,
  Instant timestamp)`.
- `mapper`: `BookMapper`, estático: `toDomain(BookCreateRequest)`, `toDomain(String isbn, BookUpdateRequest)`,
  `toResponse`, `toSummaryResponse` y `toPageResponse`.
- `filter`: `AuditLogFilter` (`OncePerRequestFilter`, `@Component`): registra método, ruta, estado y duración.
- `es.cesguiro.bookstore.config.AppConfig` (`@Configuration`) declara el `@Bean Clock`.

## Reglas de negocio

Aquí no hay reglas de negocio. El controller no contiene ningún `if` sobre los datos del libro: ni descuentos, ni
ISBN, ni campos obligatorios. La única comprobación es la forma de la paginación (`page >= 0`, `size >= 1`):
si no, `ResponseStatusException` con `400`. `page` vale 0 por defecto.

## Reglas de dependencia (DIP)

- De `domain`, el controller usa los servicios (`BookService`), el modelo y las excepciones. **Nunca** una
  interfaz de repositorio.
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

## Errores

- El controller no tiene `try-catch`.
- `GlobalExceptionHandler` (`@RestControllerAdvice`) **extiende `ResponseEntityExceptionHandler`**, sobrescribe
  `handleExceptionInternal` para responder con `ApiError` y usa el `Clock`.
- `ResourceNotFoundException` → `404`; `BusinessException` → `422`; cualquier otra → `500` con mensaje genérico y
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
