package org.biblioteca.entidades;

public interface SocioInterface {
    String getNumeroSocio();

    void setNumeroSocio(String numeroSocio);

    String getApellidos();

    void setApellidos(String apellidos);

    String getNombre();

    void setNombre(String nombre);

    String getDireccion();

    void setDireccion(String direccion);

    String getTelefono();

    void setTelefono(String telefono);

    String getNombreCompleto();

    @Override
    boolean equals(Object otro);

    @Override
    int hashCode();

    @Override
    String toString();
}
