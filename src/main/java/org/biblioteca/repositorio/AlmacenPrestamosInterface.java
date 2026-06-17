package org.biblioteca.repositorio;

import org.biblioteca.entidades.Prestamo;
import org.biblioteca.herramientas.JsonUtil;

import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.Optional;

public interface AlmacenPrestamosInterface {
    default void leerDesdeArchivo() {
        try {
            if (Files.notExists(rutaArchivo.getParent())) {
                Files.createDirectories(rutaArchivo.getParent());
            }
            if (Files.notExists(rutaArchivo)) {
                Files.writeString(rutaArchivo, "[]");
            }
            String contenido = Files.readString(rutaArchivo);
            List<Prestamo> temporal = JsonUtil.obtenerInstancia().fromJson(contenido, tipoListaPrestamos);
            if (temporal != null) {
                listaPrestamos = temporal;
            }
        } catch (IOException excepcion) {
            System.err.println("Error al leer préstamos: " + excepcion.getMessage());
        }
    }

    default void escribirEnArchivo() {
        try {
            String json = JsonUtil.obtenerInstancia().toJson(listaPrestamos, tipoListaPrestamos);
            Files.writeString(rutaArchivo, json);
        } catch (IOException excepcion) {
            System.err.println("Error al escribir préstamos: " + excepcion.getMessage());
        }
    }

    List<Prestamo> consultarTodos();

    Optional<Prestamo> consultarPorId(String identificador);

    boolean guardar(Prestamo prestamo);

    boolean borrar(String identificador);

    void actualizar(Prestamo prestamo);
}
