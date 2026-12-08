---
name: k-persistence
description: Reglas de la capa de persistencia (DAO, entidades, mappers de entidad e implementaciones de repositorio). Úsala cuando crees o modifiques DAO, entidades, repositorios o el almacenamiento en memoria o en fichero.
---

# Persistencia

## Paquetes y nombres

Todo cuelga de `es.cesguiro.bookstore.back.persistence`:

- `dao`: interfaces `BookDao` (`findAll()`, `findByIsbn(String)`, `create(BookEntity)`), `PublisherDao` y
  `AuthorDao` (`findById(long)`).
- `dao.entity`: records `BookEntity`, `PublisherEntity(id, name)` y
  `AuthorEntity(id, name, nationality, biography)`. `BookEntity` tiene los mismos componentes que el
  constructor de `Book`, en el mismo orden, con `PublisherEntity` y `List<AuthorEntity>`.
- `dao.impl`: `BookDaoImpl`, `BookDaoFile`, `PublisherDaoImpl`, `AuthorDaoImpl` y `SampleData`.
- `repository.impl`: `BookRepositoryImpl`, `PublisherRepositoryImpl`, `AuthorRepositoryImpl`.
- `repository.mapper`: `BookEntityMapper`, `PublisherEntityMapper`, `AuthorEntityMapper`, con métodos estáticos
  `toDomain` y `toEntity`.

Las búsquedas de un solo elemento devuelven `Optional`.

## DAO

- `BookDaoImpl()`: lista en memoria. `create` asigna `id = máximo + 1`. `findAll` devuelve una copia.
- `BookDaoFile(Path file, List<BookEntity> initialBooks)`: un libro por línea, campos separados por tabuladores
  y cuatro campos por autor al final.
  Orden: `id, isbn, title, synopsis, pageCount, publicationDate, basePrice, discountPercentage, publisherId,
  publisherName` y, por cada autor, `id, name, nationality, biography`. Un valor `null` se escribe vacío; los
  tabuladores y saltos de línea de un texto se cambian por espacios. `create` asigna `id = máximo + 1` y reescribe
  el fichero. Si el fichero no existe, lo crea con `initialBooks`. Las `IOException` se
  envuelven en `UncheckedIOException`.
- `SampleData` (visibilidad de paquete) contiene las editoriales y autores compartidos:

| Editorial | Autor |
|---|---|
| 1 Minotauro | 1 J. R. R. Tolkien |
| 2 Debolsillo | 2 Terry Pratchett |
| | 3 Neil Gaiman |
| | 4 Ursula K. Le Guin |


Nacionalidad y biografía: Tolkien (Británica, «Filólogo y escritor.»), Pratchett (Británica, «Creador de
Mundodisco.»), Gaiman (Británica, «Autor de novelas y cómics.») y Le Guin (Estadounidense, «Autora de
Terramar.»).

`BookDaoImpl()` nace con estos libros:

| id | ISBN | Título | Sinopsis | Págs. | Fecha | Precio | Dto. | Editorial | Autores |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 9788445000663 | El hobbit | El viaje de Bilbo Bolsón. | 288 | 1937-09-21 | 19.95 | 0 | 1 | 1 |
| 2 | 9788497596800 | Buenos presagios | Un ángel y un demonio contra el fin del mundo. | 384 | 1990-05-01 | 12.95 | 10 | 2 | 2, 3 |
| 3 | 9788445077528 | Un mago de Terramar | El aprendizaje del mago Ged. | 224 | 1968-11-01 | 17.50 | 5 | 1 | 4 |

## Reglas de negocio

Aquí no hay reglas de negocio.

## Reglas de dependencia (DIP)

- `persistence` importa `domain.model` y `domain.repository`. Nada de `controller`.
- Cada `*RepositoryImpl` implementa la interfaz de `back.domain.repository`.

## DTO y mappers

- El DAO solo conoce entidades. El repositorio solo devuelve modelo del dominio.
- La conversión se hace en el repositorio, con los mappers.

## Inyección de dependencias

Cada repositorio recibe su DAO (la interfaz) por constructor, en un atributo `final`. Ensambla `AppConfig`.

## Ejemplo mínimo

```java
@Override
public Optional<Book> findByIsbn(String isbn) {
    return bookDao.findByIsbn(isbn).map(BookEntityMapper::toDomain);
}
```

## Errores a evitar

- Devolver una entidad desde un repositorio.
- Comprobar descuentos, ISBN repetidos o calcular precios.
- Lanzar `ResourceNotFoundException`: eso es del service.
