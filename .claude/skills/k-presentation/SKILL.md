---
name: k-presentation
description: Reglas de la capa de presentación en consola (controller, DTO de entrada y salida y mapper). Úsala cuando crees o modifiques controllers, requests, responses o el mapper de DTO.
---

# Presentación

## Paquetes y nombres

La skill se llama `presentation`; el paquete, `es.cesguiro.bookstore.back.controller`:

- `BookController`: `findAll()`, `findByIsbn(String)` y `create(BookCreateRequest)`.
- `dto`: `Response<T>` (clase con `success`, `message`, `data`, constructor y getters `isSuccess()`,
  `getMessage()`, `getData()`), y los records
  `BookCreateRequest(isbn, title, synopsis, pageCount, publicationDate, basePrice, discountPercentage,
  Long publisherId, List<Long> authorIds)` y
  `BookResponse(isbn, title, synopsis, pageCount, publicationDate, price, String publisher, List<String> authors)`.
- `mapper`: `BookMapper`, con `toDomain(BookCreateRequest)` y `toResponse(Book)` estáticos.

## Reglas de negocio

Aquí no hay reglas de negocio. El controller no contiene ningún `if` sobre los datos del libro: ni descuentos,
ni ISBN, ni campos obligatorios.

## Reglas de dependencia (DIP)

- De `domain`, el controller usa los servicios (`BookService`), el modelo y las excepciones. **Nunca** una
  interfaz de repositorio.
- Nada de `persistence`.

## DTO y mappers

- Entra y sale siempre un DTO dentro de `Response<T>`, nunca el modelo. `findAll` devuelve
  `Response<List<BookResponse>>`; `findByIsbn` y `create`, `Response<BookResponse>`.
- Tipos de los DTO: los mismos que en `Book` (`int pageCount`, `LocalDate publicationDate`,
  `BigDecimal basePrice` y `price`, `int discountPercentage`).
- `BookResponse` no lleva `id`, precio base ni descuento; lleva el precio ya calculado.
- `toDomain` crea el libro con `id` 0. Sin `publisherId`, la editorial es `null`; sin `authorIds`, la lista está
  vacía: `Book` los rechaza con su mensaje.
- `findByIsbn` captura `ResourceNotFoundException` y `create` captura `BusinessException`: ambos devuelven un
  `Response` sin éxito con el mensaje de la excepción.

## Inyección de dependencias

`BookController(BookService)`, atributo `final`. Ensambla `AppConfig`.

## Ejemplo mínimo

```java
public Response<BookResponse> create(BookCreateRequest request) {
    try {
        Book book = bookService.create(BookMapper.toDomain(request));
        return new Response<>(true, "Libro creado", BookMapper.toResponse(book));
    } catch (BusinessException e) {
        return new Response<>(false, e.getMessage(), null);
    }
}
```

## Errores a evitar

- Importar entidades, DAO o repositorios.
- Capturar `Exception` en general.
- Imprimir por pantalla: de eso se encarga `front`.
