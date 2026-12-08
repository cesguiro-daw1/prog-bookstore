# prog-bookstore

Aplicación de gestión de libros de Programación (1.º DAW). Cada ejercicio de los temas tiene su
commit y su tag, así que puedes ver el código tal como queda al terminarlo.

## Soluciones

| Tema | Tags |
|---|---|
| [07 - Paquetes, librerías y Maven](https://cesguiro.es/doku.php?id=clase:daw:prog:librerias) | `t07-ej1` … `t07-ej5` |

## Uso

Necesitas JDK 25 y Maven.

```bash
git clone https://github.com/cesguiro-daw1/prog-bookstore.git
cd prog-bookstore
git checkout t07-ej5          # el ejercicio que quieras ver
mvn clean verify
java -cp target/classes es.cesguiro.bookstore.front.BookConsole
```

Para ver qué cambia de un ejercicio al siguiente: `git diff t07-ej4 t07-ej5`.
