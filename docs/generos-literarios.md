# Diseño de la clasificación por género literario

## Objetivo

Registrar el género literario de cada libro y mostrarlo en el catálogo.

## Requisitos

- Cada libro tendrá un género no vacío.
- Al añadir un libro, el programa solicitará su género.
- Al listar libros, se mostrarán el título, el autor, el género y el estado.
- Los libros de ejemplo tendrán un género asignado: *Don Quijote de la Mancha*, Novela; *La metamorfosis*, Novela corta.

## Archivos afectados

- `src/main/java/biblioteca/Libro.java`: guardar el género.
- `src/main/java/biblioteca/Biblioteca.java`: recibir y validar el género.
- `src/main/java/biblioteca/Main.java`: solicitarlo al añadir y mostrarlo al listar.
- `tests/BibliotecaTest.java`: comprobar que el género se guarda y se muestra correctamente.

## Ejemplo de uso

Al añadir *El principito*, se solicita el género, por ejemplo, `Novela corta`. Al listar el catálogo, aparece junto al título, el autor y el estado.

Si se intenta añadir un libro sin género, el programa informa que el dato es obligatorio y no registra el libro.