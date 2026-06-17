package org.biblioteca.repositorio;

import org.biblioteca.entidades.Libro;
import org.biblioteca.herramientas.JsonUtil;

import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.Optional;

public interface AlmacenLibrosInterface {
    default void leerDesdeArchivo() {
        try {
            if (Files.notExists(rutaArchivo.getParent())) {
                Files.createDirectories(rutaArchivo.getParent());
            }
            if (Files.notExists(rutaArchivo)) {
                Files.writeString(rutaArchivo, "[]");
            }
            String contenido = Files.readString(rutaArchivo);
            List<Libro> temporal = JsonUtil.obtenerInstancia().fromJson(contenido, tipoListaLibros);
            if (temporal != null) {
                listaLibros = temporal;
            }
        } catch (IOException excepcion) {
            System.err.println("Error al leer libros: " + excepcion.getMessage());
        }
    }

    default void escribirEnArchivo() {
        try {
            String json = JsonUtil.obtenerInstancia().toJson(listaLibros, tipoListaLibros);
            Files.writeString(rutaArchivo, json);
        } catch (IOException excepcion) {
            System.err.println("Error al escribir libros: " + excepcion.getMessage());
        }
    }

    List<Libro> consultarTodos();

    Optional<Libro> consultarPorIsbn(String isbn);

    boolean guardar(Libro libro);

    boolean borrar(String isbn);

    void actualizar(Libro libro);
}
