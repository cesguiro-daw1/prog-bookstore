---
name: k-domain
description: Reglas de la capa de dominio (modelo, excepciones, servicios e interfaces de repositorio). Úsala cuando crees o modifiques clases del dominio, reglas de negocio, servicios o interfaces de repositorio.
---

# Dominio

## Paquetes y nombres

Todo cuelga de `es.cesguiro.bookstore.back.domain`:

- `model`: `Book`, `Author`, `Publisher`. Clases (no records), atributos `private final`, getters `getXxx()`,
  `toString()` y ningún setter.
- `exception`: `BusinessException` y `ResourceNotFoundException`, extienden `RuntimeException` y reciben el
  mensaje en el constructor.
- `repository`: interfaces `BookRepository` (`findAll()`, `findByIsbn(String)`, `create(Book)`),
  `PublisherRepository` y `AuthorRepository` (`findById(long)`).
- `service`: interfaz `BookService` (`findAll()`, `findByIsbn(String)`, `create(Book)`).
- `service.impl`: `BookServiceImpl`.

Las búsquedas de un solo elemento en un repositorio devuelven `Optional`. `findAll()` devuelve `List<Book>`;
`create(Book)` devuelve el `Book` guardado, tanto en el repositorio como en el service; `BookService.findByIsbn`
devuelve `Book`.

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
- `findByIsbn`: si no existe, `ResourceNotFoundException` con el ISBN en el mensaje.

## Reglas de dependencia (DIP)

- `domain` solo importa del JDK y de `domain`.
- Las interfaces de repositorio son del dominio; las implementa `persistence`.

## DTO y mappers

En `domain` no hay DTO, entidades ni mappers: solo entra y sale el modelo.

## Inyección de dependencias

`BookServiceImpl(BookRepository, PublisherRepository, AuthorRepository)`, atributos `final`. Sin `new` de
implementaciones: ensambla `AppConfig`.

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
