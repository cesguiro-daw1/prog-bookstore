# prog-bookstore

Aplicación de gestión de libros de Programación (1.º DAW). Cada ejercicio de los temas tiene su
commit y su tag, así que puedes ver el código tal como queda al terminarlo.

## Soluciones

| Tema | Tags |
|---|---|
| [07 - Paquetes, librerías y Maven](https://cesguiro.es/doku.php?id=clase:daw:prog:librerias) | `t07-ej1` … `t07-ej5` |
| [08 - Arquitectura por capas](https://cesguiro.es/doku.php?id=clase:daw:prog:arquitectura) | `t08-ej1` … `t08-ej9` (ejercicios 9.1 a 9.9) |

## Uso

Necesitas JDK 25 y Maven.

```bash
git clone https://github.com/cesguiro-daw1/prog-bookstore.git
cd prog-bookstore
git checkout t08-ej9          # el ejercicio que quieras ver
mvn clean verify
java -cp target/classes es.cesguiro.bookstore.front.BookConsole
```

Para crear un libro: editoriales `1` (Minotauro) y `2` (Debolsillo); autores `1` a `4`. Desde `t08-ej8`
los libros se guardan en `books.txt`.

Para ver qué cambia de un ejercicio al siguiente: `git diff t07-ej4 t07-ej5`.
