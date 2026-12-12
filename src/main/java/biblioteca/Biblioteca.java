package biblioteca;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Locale;

/** Lógica de negocio del catálogo y los préstamos. */
public class Biblioteca {
    private final Map<Integer, Libro> libros = new LinkedHashMap<>();
    private int siguienteId = 1;

    public Libro agregar(String titulo, String autor) {
    return agregar(titulo, autor, "Sin clasificar");
}

public Libro agregar(String titulo, String autor, String genero) {
    Libro libro = new Libro(
            siguienteId,
            validar(titulo),
            validar(autor),
            validar(genero),
            null
    );
    libros.put(siguienteId++, libro);
    return libro;
}

    
    public List<Libro> listar() {
        return new ArrayList<>(libros.values());
    }

    public int contarDisponibles() {
    int total = 0;
    for (Libro libro : libros.values()) {
        if (libro.disponible()) {
            total++;
        }
    }
    return total;
}

public int contarPrestados() {
    return libros.size() - contarDisponibles();
}

public Map<String, Integer> contarPorGenero() {
    Map<String, Integer> cantidades = new LinkedHashMap<>();
    for (Libro libro : libros.values()) {
        cantidades.merge(libro.genero(), 1, Integer::sum);
    }
    return cantidades;
}

    public List<Libro> buscar(String consulta) {
    if (consulta == null || consulta.isBlank()) return List.of();

    String texto = consulta.strip().toLowerCase(Locale.ROOT);
    return libros.values().stream()
            .filter(libro -> libro.titulo().toLowerCase(Locale.ROOT).contains(texto)
                    || libro.autor().toLowerCase(Locale.ROOT).contains(texto))
            .toList();
}

    public boolean prestar(int id, String persona) {
        Libro libro = libros.get(id);
        if (libro == null || !libro.disponible()) return false;
        libros.put(id, new Libro(id, libro.titulo(), libro.autor(), libro.genero(), validar(persona)));
        return true;
    }

    public boolean devolver(int id) {
        Libro libro = libros.get(id);
        if (libro == null || libro.disponible()) return false;
        libros.put(id, new Libro(id, libro.titulo(), libro.autor(), libro.genero(), null));
        return true;
    }

    public boolean eliminar(int id) {
        Libro libro = libros.get(id);
        if (libro == null || !libro.disponible()) return false;
        libros.remove(id);
        return true;
    }

    private static String validar(String texto) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("El texto no puede estar vacío.");
        }
        return texto.strip();
    }
}
