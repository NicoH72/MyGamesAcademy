package com.mygamesacademy.mygamesacademy.model;

public class VideojuegoDigital extends Videojuego {

    private double tamanoGB;
    private String tipoLicencia;

    public VideojuegoDigital(String codigo, String titulo,
                             String plataforma, String genero,
                             int precioBase, int stock,
                             Proveedor proveedor,
                             double tamanoGB, String tipoLicencia) {

        super(codigo, titulo, plataforma, genero,
                precioBase, stock, proveedor);

        setTamanoGB(tamanoGB);
        setTipoLicencia(tipoLicencia);
    }

    public double getTamanoGB() {
        return tamanoGB;
    }

    public void setTamanoGB(double tamanoGB) {
        if (!Double.isFinite(tamanoGB)
                || tamanoGB < 0.1 || tamanoGB > 500) {

            throw new IllegalArgumentException(
                    "El tamano debe estar entre 0.1 y 500 GB");
        }

        this.tamanoGB = tamanoGB;
    }

    public String getTipoLicencia() {
        return tipoLicencia;
    }

    public void setTipoLicencia(String tipoLicencia) {
        if (!"Estandar".equals(tipoLicencia)
                && !"Premium".equals(tipoLicencia)) {

            throw new IllegalArgumentException(
                    "Tipo de licencia no valido");
        }

        this.tipoLicencia = tipoLicencia;
    }

    @Override
    public double calcularPrecioFinal() {
        return getPrecioBase() * 0.90;
    }

    @Override
    public String getTipo() {
        return "Digital";
    }
}