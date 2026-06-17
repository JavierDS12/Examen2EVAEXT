package org.biblioteca.repositorio;

import org.biblioteca.entidades.Socio;
import org.biblioteca.herramientas.JsonUtil;

import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.Optional;

public interface AlmacenSociosInterface {
    default void leerDesdeArchivo() {
        try {
            if (Files.notExists(rutaArchivo.getParent())) {
                Files.createDirectories(rutaArchivo.getParent());
            }
            if (Files.notExists(rutaArchivo)) {
                Files.writeString(rutaArchivo, "[]");
            }
            String contenido = Files.readString(rutaArchivo);
            List<Socio> temporal = JsonUtil.obtenerInstancia().fromJson(contenido, tipoListaSocios);
            if (temporal != null) {
                listaSocios = temporal;
            }
        } catch (IOException excepcion) {
            System.err.println("Error al leer socios: " + excepcion.getMessage());
        }
    }

    default void escribirEnArchivo() {
        try {
            String json = JsonUtil.obtenerInstancia().toJson(listaSocios, tipoListaSocios);
            Files.writeString(rutaArchivo, json);
        } catch (IOException excepcion) {
            System.err.println("Error al escribir socios: " + excepcion.getMessage());
        }
    }

    List<Socio> consultarTodos();

    Optional<Socio> consultarPorNumero(String numeroSocio);

    boolean guardar(Socio socio);

    boolean borrar(String numeroSocio);
}
