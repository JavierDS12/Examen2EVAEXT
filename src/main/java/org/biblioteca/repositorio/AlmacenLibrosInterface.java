package org.biblioteca.repositorio;

import org.biblioteca.entidades.Libro;
import org.biblioteca.herramientas.JsonUtil;

import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.Optional;

public interface AlmacenLibrosInterface {
    private void leerDesdeArchivo() {
    }

    default void escribirEnArchivo() {
    }

    List<Libro> consultarTodos();

    Optional<Libro> consultarPorIsbn(String isbn);

    boolean guardar(Libro libro);

    boolean borrar(String isbn);

    void actualizar(Libro libro);
}
