import biblioteca.Biblioteca;
import biblioteca.Libro;

public class BibliotecaTest {
    private static int pruebas = 0;

    private static void comprobar(boolean condicion, String nombre) {
        if (!condicion) throw new AssertionError(nombre);
        pruebas++;
        System.out.println("PASS: " + nombre);
    }

    public static void main(String[] args) {
        Biblioteca b = new Biblioteca();
        Libro a = b.agregar("Libro A", "Autor A");
        Libro c = b.agregar("Libro B", "Autor B");
        comprobar(b.buscar("libro a").size() == 1
        && b.buscar("libro a").get(0).id() == a.id(), "Búsqueda parcial por título");
        comprobar(b.buscar("AUTOR B").size() == 1
        && b.buscar("AUTOR B").get(0).id() == c.id(), "Búsqueda por autor sin distinguir mayúsculas");
        comprobar(a.id() != c.id() && b.listar().size() == 2, "Alta e identificadores únicos");
        comprobar(a.disponible(), "Disponibilidad inicial");
        comprobar(b.prestar(a.id(), "Ana") && !b.listar().get(0).disponible(), "Préstamo");
        comprobar(!b.prestar(a.id(), "Luis"), "Rechazar préstamo duplicado");
        comprobar(!b.eliminar(a.id()), "No eliminar un libro prestado");
        comprobar(b.devolver(a.id()) && b.listar().get(0).disponible(), "Devolución");
        comprobar(!b.devolver(a.id()), "Rechazar devolución duplicada");
        comprobar(b.eliminar(a.id()) && b.listar().size() == 1, "Eliminar libro disponible");
        comprobar(!b.prestar(999, "Ana") && !b.devolver(999) && !b.eliminar(999), "ID inexistente");
        boolean invalido = false;
        try { b.agregar(" ", "Autor"); } catch (IllegalArgumentException ex) { invalido = true; }
        comprobar(invalido && b.listar().size() == 1, "Validación de título vacío");
        comprobar(b.buscar("inexistente").isEmpty(), "Búsqueda sin coincidencias");
        comprobar(b.buscar(" ").isEmpty(), "Búsqueda vacía");
        Libro d = b.agregar("Libro C", "Autor C", "Fantasía");
        comprobar("Fantasía".equals(d.genero()), "Guardar género");
        comprobar(b.prestar(d.id(), "Luis")
        && "Fantasía".equals(b.listar().get(1).genero()), "Conservar género al prestar");
        comprobar(b.devolver(d.id())
        && "Fantasía".equals(b.listar().get(1).genero()), "Conservar género al devolver");
        boolean generoInvalido = false;
        try {
        b.agregar("Libro D", "Autor D", " ");
        } catch (IllegalArgumentException ex) {
        generoInvalido = true;
        }
        comprobar(generoInvalido, "Rechazar género vacío");
          Biblioteca estadisticas = new Biblioteca();
       comprobar(estadisticas.contarDisponibles() == 0
               && estadisticas.contarPrestados() == 0
               && estadisticas.contarPorGenero().isEmpty(),
               "Estadísticas con catálogo vacío");

       Libro novela1 = estadisticas.agregar("Novela A", "Autor A", "Novela");
       estadisticas.agregar("Novela B", "Autor B", "Novela");
       estadisticas.agregar("Relato A", "Autor C", "Novela corta");

       comprobar(estadisticas.listar().size() == 3, "Total de libros en estadísticas");
       comprobar(estadisticas.contarDisponibles() == 3
               && estadisticas.contarPrestados() == 0,
               "Conteo inicial de disponibilidad");

       var porGenero = estadisticas.contarPorGenero();
       comprobar(Integer.valueOf(2).equals(porGenero.get("Novela"))
               && Integer.valueOf(1).equals(porGenero.get("Novela corta")),
               "Conteo de libros por género");

       estadisticas.prestar(novela1.id(), "Ana");
       comprobar(estadisticas.contarDisponibles() == 2
               && estadisticas.contarPrestados() == 1,
               "Actualizar estadísticas tras un préstamo");
        
        System.out.println(pruebas + " pruebas superadas.");
    }
}
