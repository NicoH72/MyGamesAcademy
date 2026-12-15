package com.mygamesacademy.mygamesacademy.model;

public class Proveedor {

    private int id;
    private String nombre;
    private String telefono;
    private String correo;

    public Proveedor(int id, String nombre,
                     String telefono, String correo) {
        this.id = id;
        setNombre(nombre);
        setTelefono(telefono);
        setCorreo(correo);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException(
                    "El nombre del proveedor es obligatorio");
        }

        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || !telefono.matches("[0-9]{9}")) {
            throw new IllegalArgumentException(
                    "El telefono debe contener 9 digitos");
        }

        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        if (correo == null ||
                !correo.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            throw new IllegalArgumentException(
                    "El correo no es valido");
        }

        this.correo = correo;
    }

    @Override
    public String toString() {
        return nombre;
    }

}
