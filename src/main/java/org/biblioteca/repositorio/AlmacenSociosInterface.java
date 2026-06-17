package org.biblioteca.repositorio;

import org.biblioteca.entidades.Socio;
import org.biblioteca.herramientas.JsonUtil;

import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.Optional;

public interface AlmacenSociosInterface {
    default void leerDesdeArchivo() {

    }

    default void escribirEnArchivo() {

    }

    List<Socio> consultarTodos();

    Optional<Socio> consultarPorNumero(String numeroSocio);

    boolean guardar(Socio socio);

    boolean borrar(String numeroSocio);
}
