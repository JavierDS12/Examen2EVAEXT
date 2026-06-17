package org.biblioteca.entidades;

import java.util.Objects;

public class Libro implements LibroInterface {
    private String isbn;
    private String titulo;
    private String autor;
    private String editorial;
    private int ejemplaresDisponibles;
    private int ejemplaresTotales;

    public Libro() {
    }

    public Libro(String isbn, String titulo, String autor, String editorial, int ejemplaresTotales, int ejemplaresDisponibles) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.editorial = editorial;
        this.ejemplaresTotales = ejemplaresTotales;
        this.ejemplaresDisponibles = ejemplaresDisponibles;
    }

    @Override
    public String getIsbn() {
        return isbn;
    }

    @Override
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    @Override
    public String getTitulo() {
        return titulo;
    }

    @Override
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    @Override
    public String getAutor() {
        return autor;
    }

    @Override
    public void setAutor(String autor) {
        this.autor = autor;
    }

    @Override
    public String getEditorial() {
        return editorial;
    }

    @Override
    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    @Override
    public int getEjemplaresDisponibles() {
        return ejemplaresDisponibles;
    }

    @Override
    public void setEjemplaresDisponibles(int ejemplaresDisponibles) {
        this.ejemplaresDisponibles = ejemplaresDisponibles;
    }

    @Override
    public int getEjemplaresTotales() {
        return ejemplaresTotales;
    }

    @Override
    public void setEjemplaresTotales(int ejemplaresTotales) {
        this.ejemplaresTotales = ejemplaresTotales;
    }

    @Override
    public boolean hayDisponibilidad() {
        return ejemplaresDisponibles > 0;
    }

    @Override
    public boolean equals(Object otro) {
        if (this == otro) return true;
        if (!(otro instanceof Libro)) return false;
        Libro libro = (Libro) otro;
        return Objects.equals(isbn, libro.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }

    @Override
    public String toString() {
        return "Libro{" +
                "isbn='" + isbn + '\'' +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", editorial='" + editorial + '\'' +
                ", ejemplaresDisponibles=" + ejemplaresDisponibles +
                ", ejemplaresTotales=" + ejemplaresTotales +
                '}';
    }
}

