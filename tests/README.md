# Pruebas de Biblioteca-FP

Ejecutar las pruebas automatizadas indicadas en el README principal. No requieren dependencias adicionales.

## Casos manuales iniciales

| ID | Acción | Resultado esperado |
|---|---|---|
| T01 | Arrancar y listar | Dos libros disponibles de ejemplo. |
| T02 | Añadir libro con título y autor | Nuevo libro con ID único. |
| T03 | Prestar libro disponible | Figura el nombre del prestatario. |
| T04 | Intentar volver a prestar ese libro | Operación rechazada. |
| T05 | Intentar eliminar libro prestado | Operación rechazada. |
| T06 | Devolver libro | Disponible de nuevo. |
| T07 | Eliminar libro disponible | Desaparece del catálogo. |
| T08 | Introducir ID inexistente o texto en lugar del ID | Mensaje de error; el programa continúa. |
| T09 | Introducir título vacío | Alta rechazada. |
| T10 | Salir y reiniciar | Se restaura el catálogo inicial (no hay persistencia). |

Para cada nueva Milestone, añadir casos de prueba y registrar resultados esperados, obtenidos y PASS/FAIL.

## Prueba manual: género literario

Añade un libro con un género, lista el catálogo y comprueba que aparece. Préstalo y devuélvelo para verificar que el género se conserva. Intenta añadir otro libro sin género y confirma que se rechaza.

## Pruebas del resumen estadístico

| Caso | Preparación | Resultado esperado |
|---|---|---|
| Catálogo vacío | No añadir libros | Total, disponibles y prestados muestran 0; no hay errores. |
| Libros de varios géneros | Añadir 2 novelas y 2 novelas cortas | El resumen muestra 2 libros de cada género. |
| Disponibilidad | Prestar 1 de los 4 libros | Total: 4; disponibles: 3; prestados: 1. |

### Ejemplo de resultado esperado

Con 4 libros: 2 novelas y 2 novelas cortas; 3 disponibles y 1 prestado:

```text
Total de libros: 4
Disponibles: 3
Prestados: 1
Libros por género:
  Novela: 2
  Novela corta: 2
```

Al elegir la opción de estadísticas con el catálogo vacío:

```text
Total de libros: 0
Disponibles: 0
Prestados: 0
Libros por género:
  (sin libros)
```