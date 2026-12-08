# prog-bookstore

Aplicación de gestión de libros de Programación (1.º DAW). Cada ejercicio de los temas tiene su
commit y su tag, así que puedes ver el código tal como queda al terminarlo.

## Soluciones

| Tema | Tags |
|---|---|
| [07 - Paquetes, librerías y Maven](https://cesguiro.es/doku.php?id=clase:daw:prog:librerias) | `t07-ej1` … `t07-ej5` |
| [08 - Arquitectura por capas](https://cesguiro.es/doku.php?id=clase:daw:prog:arquitectura) | `t08-ej1` … `t08-ej9` (ejercicios 8.1 a 8.9) |
| [08.2 - Skills y agentes](https://cesguiro.es/doku.php?id=clase:daw:prog:ia_skills) | `t08.2-ej1` … `t08.2-ej6` (ejercicios 8.2.1 a 8.2.6) |
| [09 - APIs REST](https://cesguiro.es/doku.php?id=clase:daw:prog:api) | `t09-ej1` … `t09-ej6` (ejercicios 9.1 a 9.6) |
| [10 - Spring Boot](https://cesguiro.es/doku.php?id=clase:daw:prog:spring) | `t10-ej1` … `t10-ej8` |
| [11 - Comunicación entre aplicaciones](https://cesguiro.es/doku.php?id=clase:daw:prog:comunicacion) | `t11-ej2` … `t11-ej7` (el 11.1 está en [prog-distributor](https://github.com/cesguiro-daw1/prog-distributor)) |
| [12 - Autenticación y autorización](https://cesguiro.es/doku.php?id=clase:daw:prog:login) | `t12-ej1` … `t12-ej8` |

## Tema 09

El diseño de la API (ejercicios 9.1 y 9.2) está en [docs/t09-api.md](docs/t09-api.md). Los de Jackson (9.3 a 9.6)
son un proyecto aparte, en `json/`:

```bash
cd json
mvn compile exec:java -Dexec.mainClass=es.cesguiro.bookstore.json.FirstJson   # 9.3
```

Los otros son `ListRoundTrip` (9.4), `DatesAndNames` (9.5) e `InvalidJson` (9.6).

## Uso

Necesitas JDK 25.

```bash
git clone https://github.com/cesguiro-daw1/prog-bookstore.git
cd prog-bookstore
git checkout t12-ej8          # el ejercicio que quieras ver
```

Desde el tema 10 es una API con Spring Boot en el puerto 8080 (configurable en `.env`, ver `.env.example`):

```bash
./mvnw spring-boot:run
curl -i http://localhost:8080/api/v1/books
```

Desde el ejercicio 12.7 hacen falta dos API Keys: copia `.env.example` como `.env` y da valor a
`BOOKSTORE_API_KEY` y `DISTRIBUTOR_API_KEY` (cada una, con `openssl rand -base64 32`). La segunda debe ser la misma
que en la distribuidora. Sin ellas la aplicación no arranca.

Para crear libros (tema 12) hay que iniciar sesión con `admin` / `admin1234`; `ana` / `ana1234` no tiene permiso.
Son usuarios de prueba, solo para usar en local.

Hasta el tema 08.2 (`t07-…`, `t08-…`) es una aplicación de consola, y necesitas Maven:

```bash
mvn clean verify
java -cp target/classes es.cesguiro.bookstore.front.BookConsole
```

Para crear un libro: editoriales `1` (Minotauro) y `2` (Debolsillo); autores `1` a `4`.

Desde el ejercicio 11.2, la disponibilidad de un libro la da la distribuidora
([prog-distributor](https://github.com/cesguiro-daw1/prog-distributor)), en `http://localhost:8081`
(configurable con `DISTRIBUTOR_URL`). Si no está arrancada, el detalle responde con `"availability":null`.

Las skills y el agente del tema 08.2 están en `.claude/`.

Para ver qué cambia de un ejercicio al siguiente: `git diff t10-ej4 t10-ej5`.

### Notas del tema 10

- Ejercicio 10.2: sin `@Repository` en `BookDaoImpl`, el arranque falla con `required a bean of type
  '…persistence.dao.BookDao' that could not be found`.
- No se migra `BookDaoFile` (ejercicio 8.8): la API usa el DAO en memoria.
