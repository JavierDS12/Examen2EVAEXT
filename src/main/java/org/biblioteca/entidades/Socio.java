package org.biblioteca.entidades;

import java.util.Objects;

public class Socio implements SocioInterface {
    private String numeroSocio;
    private String apellidos;
    private String nombre;
    private String direccion;
    private String telefono;

    public Socio() {
    }

    public Socio(String numeroSocio, String apellidos, String nombre, String direccion, String telefono) {
        this.numeroSocio = numeroSocio;
        this.apellidos = apellidos;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    @Override
    public String getNumeroSocio() {
        return numeroSocio;
    }

    @Override
    public void setNumeroSocio(String numeroSocio) {
        this.numeroSocio = numeroSocio;
    }

    @Override
    public String getApellidos() {
        return apellidos;
    }

    @Override
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String getDireccion() {
        return direccion;
    }

    @Override
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    @Override
    public String getTelefono() {
        return telefono;
    }

    @Override
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public String getNombreCompleto() {
        return nombre + " " + apellidos;
    }

    @Override
    public boolean equals(Object otro) {
        if (this == otro) return true;
        if (!(otro instanceof Socio)) return false;
        Socio socio = (Socio) otro;
        return Objects.equals(numeroSocio, socio.numeroSocio);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numeroSocio);
    }

    @Override
    public String toString() {
        return "Socio{" +
                "numeroSocio='" + numeroSocio + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", nombre='" + nombre + '\'' +
                ", direccion='" + direccion + '\'' +
                ", telefono='" + telefono + '\'' +
                '}';
    }
}

