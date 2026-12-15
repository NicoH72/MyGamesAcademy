package com.mygamesacademy.mygamesacademy.model;

public abstract class Videojuego implements GestionStock {

    private final String codigo;
    private String titulo;
    private String plataforma;
    private String genero;
    private int precioBase;
    private int stock;
    private String estado;
    private Proveedor proveedor;

    public Videojuego(String codigo, String titulo,
                      String plataforma, String genero,
                      int precioBase, int stock,
                      Proveedor proveedor) {

        if (codigo == null || !codigo.matches("VG-[0-9]{4}")) {
            throw new IllegalArgumentException(
                    "El codigo debe tener el formato VG-0001");
        }

        this.codigo = codigo;

        setTitulo(titulo);
        setPlataforma(plataforma);
        setGenero(genero);
        setPrecioBase(precioBase);
        setStock(stock);
        setProveedor(proveedor);

        this.estado = "Pendiente";
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException(
                    "El titulo es obligatorio");
        }

        this.titulo = titulo;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        if (!"PC".equals(plataforma)
                && !"PlayStation".equals(plataforma)
                && !"Xbox".equals(plataforma)
                && !"Nintendo".equals(plataforma)) {

            throw new IllegalArgumentException(
                    "Plataforma no valida");
        }

        this.plataforma = plataforma;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        if (!"Accion".equals(genero)
                && !"Aventura".equals(genero)
                && !"Deportes".equals(genero)
                && !"RPG".equals(genero)
                && !"Estrategia".equals(genero)) {

            throw new IllegalArgumentException(
                    "Genero no valido");
        }

        this.genero = genero;
    }

    public int getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(int precioBase) {
        if (precioBase < 1 || precioBase > 200000) {
            throw new IllegalArgumentException(
                    "El precio debe estar entre 1 y 200000");
        }

        this.precioBase = precioBase;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock < 0 || stock > 1000) {
            throw new IllegalArgumentException(
                    "El stock debe estar entre 0 y 1000");
        }

        this.stock = stock;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (!"Pendiente".equals(estado)
                && !"Disponible".equals(estado)
                && !"Retirado".equals(estado)) {

            throw new IllegalArgumentException(
                    "Estado no valido");
        }

        this.estado = estado;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        if (proveedor == null) {
            throw new IllegalArgumentException(
                    "Debe seleccionar un proveedor");
        }

        this.proveedor = proveedor;
    }

    @Override
    public void aumentarStock(int cantidad) {
        if (cantidad <= 0 || cantidad > 1000 - stock) {
            throw new IllegalArgumentException(
                    "Cantidad de stock no valida");
        }

        setStock(stock + cantidad);
    }

    @Override
    public void disminuirStock(int cantidad) {
        if (cantidad <= 0 || cantidad > stock) {
            throw new IllegalArgumentException(
                    "Stock insuficiente o cantidad no valida");
        }

        setStock(stock - cantidad);
    }

    public abstract double calcularPrecioFinal();

    public abstract String getTipo();

    @Override
    public String toString() {
        return codigo + " - " + titulo;
    }
}