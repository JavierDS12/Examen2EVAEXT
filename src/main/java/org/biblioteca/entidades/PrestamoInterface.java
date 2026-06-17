package org.biblioteca.entidades;

import java.time.LocalDate;

public interface PrestamoInterface {
    String getIdentificador();

    void setIdentificador(String identificador);

    String getIsbnLibro();

    void setIsbnLibro(String isbnLibro);

    String getNumeroSocio();

    void setNumeroSocio(String numeroSocio);

    LocalDate getFechaPrestamo();

    void setFechaPrestamo(LocalDate fechaPrestamo);

    LocalDate getFechaDevolucionPrevista();

    void setFechaDevolucionPrevista(LocalDate fechaDevolucionPrevista);

    LocalDate getFechaDevolucionReal();

    void setFechaDevolucionReal(LocalDate fechaDevolucionReal);

    boolean isActivo();

    void setActivo(boolean activo);

    boolean estaRetrasado();

    @Override
    boolean equals(Object otro);

    @Override
    int hashCode();

    @Override
    String toString();
}
