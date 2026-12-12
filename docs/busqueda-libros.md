# Búsqueda de libros

## Objetivo

Permitir localizar libros del catálogo por título o por autor.

## Funcionamiento propuesto

- Se añadirá una opción para buscar libros en el menú.
- La búsqueda aceptará coincidencias parciales en el título o el autor.
- No distinguirá entre mayúsculas y minúsculas.
- Los resultados mostrarán el ID, título, autor y estado del libro.
- Si no hay coincidencias, se mostrará un mensaje informativo.
- Las opciones actuales del menú conservarán su funcionamiento.

## Criterios de aceptación

- Se puede buscar por título y por autor.
- Los resultados muestran la información del libro.
- Una búsqueda sin coincidencias informa al usuario.

## Ejemplos

- `quijo` encuentra *Don Quijote de la Mancha*.
- `CERVANTES` encuentra libros cuyo autor sea Miguel de Cervantes.
- `asimov` no encuentra coincidencias y muestra el mensaje informativo.