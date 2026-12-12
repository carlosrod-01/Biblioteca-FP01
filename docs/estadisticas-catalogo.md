# Diseño del resumen estadístico del catálogo

## Objetivo

Mostrar un resumen que permita conocer la cantidad y disponibilidad de los libros del catálogo.

## Estadísticas

- **Total:** todos los libros registrados.
- **Disponibles:** libros que no están prestados.
- **Prestados:** libros que tienen una persona prestataria.
- **Por género:** cantidad de libros registrados en cada género.

Las cantidades por género incluyen todos los libros, estén disponibles o prestados. El resumen no modifica el catálogo.

## Ejemplos y casos

Con 4 libros, de los cuales 3 están disponibles y 1 prestado, el resumen muestra:

- Total: 4
- Disponibles: 3
- Prestados: 1

Si hay 2 novelas y 2 libros de novela corta, muestra esas cantidades por género.

Con el catálogo vacío, todas las cantidades son 0. No se produce ningún error.