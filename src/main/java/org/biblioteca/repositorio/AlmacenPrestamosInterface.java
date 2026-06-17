package org.biblioteca.repositorio;

import org.biblioteca.entidades.Prestamo;
import org.biblioteca.herramientas.JsonUtil;

import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.Optional;

public interface AlmacenPrestamosInterface {
    default void leerDesdeArchivo() {

    }

    default void escribirEnArchivo() {

    }

    List<Prestamo> consultarTodos();

    Optional<Prestamo> consultarPorId(String identificador);

    boolean guardar(Prestamo prestamo);

    boolean borrar(String identificador);

    void actualizar(Prestamo prestamo);
}
