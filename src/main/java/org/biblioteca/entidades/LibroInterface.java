package org.biblioteca.entidades;

public interface LibroInterface {
    String getIsbn();

    void setIsbn(String isbn);

    String getTitulo();

    void setTitulo(String titulo);

    String getAutor();

    void setAutor(String autor);

    String getEditorial();

    void setEditorial(String editorial);

    int getEjemplaresDisponibles();

    void setEjemplaresDisponibles(int ejemplaresDisponibles);

    int getEjemplaresTotales();

    void setEjemplaresTotales(int ejemplaresTotales);

    boolean hayDisponibilidad();

    @Override
    boolean equals(Object otro);

    @Override
    int hashCode();

    @Override
    String toString();
}
