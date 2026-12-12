package biblioteca;

import java.util.Scanner;
import java.util.List;

/** Interfaz de consola. */
public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        biblioteca.agregar("Don Quijote de la Mancha", "Miguel de Cervantes", "Novela");
        biblioteca.agregar("La metamorfosis", "Franz Kafka", "Novela corta");
        try (Scanner entrada = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n=== Biblioteca-FP v1.0 ===");
                System.out.println("1. Listar libros\n2. Añadir libro\n3. Prestar libro\n4. Devolver libro\n5. Eliminar libro\n6. Buscar libros\n7. Ver estadísticas del catálogo\n0. Salir");
                System.out.print("Opción: ");
                if (!entrada.hasNextLine()) return;
                String opcion = entrada.nextLine().strip();
                try {
                    switch (opcion) {
                        case "1" -> {
    if (biblioteca.listar().isEmpty()) {
        System.out.println("Catálogo vacío.");
    }
    for (Libro libro : biblioteca.listar()) {
        String estado = libro.disponible()
                ? "Disponible"
                : "Prestado a " + libro.prestatario();
        System.out.printf(
                "%d | %s | %s | %s | %s%n",
                libro.id(), libro.titulo(), libro.autor(), libro.genero(), estado
        );
    }
}
                        case "2" -> {
                            String titulo = leer(entrada, "Título: ");
                            String autor = leer(entrada, "Autor: ");
                            String genero = leer(entrada, "Género: ");
                            Libro libro = biblioteca.agregar(titulo, autor);
                            System.out.println("Libro añadido. ID: " + libro.id());
                        }
                        case "3" -> {
                            int id = Integer.parseInt(leer(entrada, "ID: "));
                            String persona = leer(entrada, "Nombre del prestatario: ");
                            System.out.println(biblioteca.prestar(id, persona) ? "Préstamo registrado." : "Libro inexistente o no disponible.");
                        }
                        case "4" -> {
                            int id = Integer.parseInt(leer(entrada, "ID: "));
                            System.out.println(biblioteca.devolver(id) ? "Devolución registrada." : "Libro inexistente o no prestado.");
                        }
                        case "5" -> {
                            int id = Integer.parseInt(leer(entrada, "ID: "));
                            System.out.println(biblioteca.eliminar(id) ? "Libro eliminado." : "Libro inexistente o prestado.");
                        }
                        case "6" -> {
                            String consulta = leer(entrada, "Título o autor: ");
                            List<Libro> resultados = biblioteca.buscar(consulta);
                            if (resultados.isEmpty()) {
                            System.out.println("No se encontraron libros.");
                            } else {
                            for (Libro libro : resultados) {
                            String estado = libro.disponible() ? "Disponible" : "Prestado a " + libro.prestatario();
                            System.out.printf("%d | %s | %s | %s | %s%n", libro.id(), libro.titulo(), libro.autor(), libro.genero(), estado);      
                      }
                   }
            }

                        case "7" -> {
    System.out.println("Total de libros: " + biblioteca.listar().size());
    System.out.println("Disponibles: " + biblioteca.contarDisponibles());
    System.out.println("Prestados: " + biblioteca.contarPrestados());
    System.out.println("Libros por género:");

    var cantidades = biblioteca.contarPorGenero();
    if (cantidades.isEmpty()) {
        System.out.println("  (sin libros)");
    } else {
        cantidades.forEach((genero, cantidad) ->
                System.out.println("  " + genero + ": " + cantidad));
    }
}
                  
                    
                        
                        case "0" -> { System.out.println("Hasta pronto."); return; }
                        default -> System.out.println("Opción no válida.");
                    }
                } catch (IllegalArgumentException ex) {
                    System.out.println("Entrada no válida: " + ex.getMessage());
                } catch (java.util.NoSuchElementException ex) {
                    return;
                }
            }
        }
    }

    private static String leer(Scanner entrada, String mensaje) {
        System.out.print(mensaje);
        return entrada.nextLine();
    }
}
