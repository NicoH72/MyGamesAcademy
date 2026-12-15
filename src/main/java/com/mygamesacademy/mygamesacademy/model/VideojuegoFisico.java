package com.mygamesacademy.mygamesacademy.model;

public class VideojuegoFisico extends Videojuego {

    private String formato;
    private String condicion;

    public VideojuegoFisico(String codigo, String titulo,
                            String plataforma, String genero,
                            int precioBase, int stock,
                            Proveedor proveedor,
                            String formato, String condicion) {

        super(codigo, titulo, plataforma, genero,
                precioBase, stock, proveedor);

        setFormato(formato);
        setCondicion(condicion);
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        if (!"DVD".equals(formato)
                && !"Cartucho".equals(formato)
                && !"Blu-ray".equals(formato)) {

            throw new IllegalArgumentException(
                    "Formato fisico no valido");
        }

        this.formato = formato;
    }

    public String getCondicion() {
        return condicion;
    }

    public void setCondicion(String condicion) {
        if (!"Nuevo".equals(condicion)
                && !"Usado".equals(condicion)) {

            throw new IllegalArgumentException(
                    "Condicion no valida");
        }

        this.condicion = condicion;
    }

    @Override
    public double calcularPrecioFinal() {
        return getPrecioBase() + 3000;
    }

    @Override
    public String getTipo() {
        return "Fisico";
    }
}