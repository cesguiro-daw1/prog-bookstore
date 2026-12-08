# Contrato de la API de libros

## Ejercicio 8.1: endpoints

| Operación | Método y URL | Éxito | Errores | DTO de entrada | DTO de salida |
|---|---|---|---|---|---|
| Listar | `GET /api/v1/books?page=0&size=10` | `200` | `400`, `500` | — | Página de `BookSummaryResponse` |
| Buscar por título | `GET /api/v1/books?title=java&page=0&size=10` | `200` | `400`, `500` | — | Página de `BookSummaryResponse` |
| Detalle | `GET /api/v1/books/{isbn}` | `200` | `404`, `500` | — | `BookResponse` |
| Crear | `POST /api/v1/books` | `201` + `Location: /api/v1/books/{isbn}` | `400`, `415`, `422`, `500` | `BookCreateRequest` | `BookResponse` |
| Reemplazar (opcional) | `PUT /api/v1/books/{isbn}` | `200` | `400`, `404`, `415`, `422`, `500` | `BookUpdateRequest` | `BookResponse` |
| Eliminar (opcional) | `DELETE /api/v1/books/{isbn}` | `204` | `404`, `500` | — | — |

Buscar es el mismo recurso que listar, filtrado con un *query param*: no necesita otra ruta.

### Query params

| Parámetro | Significado | Si no llega |
|---|---|---|
| `title` | Texto que debe contener el título | No se filtra |
| `page` | Número de página, desde 0 | `0` |
| `size` | Elementos por página | `10` |

Un `page` o `size` que no sea un número válido responde `400`. Una búsqueda sin resultados responde `200` con
`content` vacío.

### DTO

| DTO | Campos |
|---|---|
| `BookSummaryResponse` | `isbn`, `title`, `authors` (nombres) |
| `BookResponse` | `isbn`, `title`, `synopsis`, `pageCount`, `publicationDate`, `price`, `publisher`, `authors` |
| `BookCreateRequest` | `isbn`, `title`, `synopsis`, `pageCount`, `publicationDate`, `basePrice`, `discountPercentage`, `publisherId`, `authorIds` |
| `BookUpdateRequest` | Como `BookCreateRequest`, sin `isbn`: va en la URL |

La página añade a `content` los campos `page`, `size`, `totalElements` y `totalPages`.

## Ejercicio 8.2: contrato de error

```java
public record ApiError(int status, String message, Instant timestamp) {
}
```

Libro inexistente, `404`:

```json
{ "status": 404, "message": "No existe ningún libro con el ISBN 9780000000000", "timestamp": "2026-12-06T10:15:30Z" }
```

ISBN repetido (regla de negocio), `422`:

```json
{ "status": 422, "message": "Ya existe un libro con el ISBN 9780134685991", "timestamp": "2026-12-06T10:15:30Z" }
```

JSON inválido, `400`:

```json
{ "status": 400, "message": "El cuerpo de la petición no es un JSON válido", "timestamp": "2026-12-06T10:15:30Z" }
```

Fallo interno, `500`. El mensaje es genérico: la traza se registra en el servidor y no se envía al cliente.

```json
{ "status": 500, "message": "Se ha producido un error interno", "timestamp": "2026-12-06T10:15:30Z" }
```
