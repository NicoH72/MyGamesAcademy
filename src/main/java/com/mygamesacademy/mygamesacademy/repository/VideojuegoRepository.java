package com.mygamesacademy.mygamesacademy.repository;

import com.mygamesacademy.mygamesacademy.dao.VideojuegoDAO;
import com.mygamesacademy.mygamesacademy.dao.VideojuegoDAOImpl;
import com.mygamesacademy.mygamesacademy.model.Videojuego;

import java.sql.SQLException;
import java.util.List;
import java.util.Locale;

public class VideojuegoRepository {

    private final VideojuegoDAO dao;

    public VideojuegoRepository() {
        this.dao = new VideojuegoDAOImpl();
    }

    public void agregar(Videojuego videojuego) throws SQLException {

        if (videojuego == null) {
            throw new IllegalArgumentException(
                    "El videojuego es obligatorio");
        }

        if (dao.buscarPorCodigo(videojuego.getCodigo()) != null) {
            throw new IllegalArgumentException(
                    "Ya existe un videojuego con ese codigo");
        }

        videojuego.setEstado("Pendiente");

        dao.agregar(videojuego);
    }

    public List<Videojuego> listar() throws SQLException {
        return dao.listar();
    }

    public Videojuego buscarPorCodigo(String codigo)
            throws SQLException {

        return dao.buscarPorCodigo(codigo);
    }

    public void actualizar(Videojuego videojuego)
            throws SQLException {

        if (videojuego == null) {
            throw new IllegalArgumentException(
                    "El videojuego es obligatorio");
        }

        Videojuego existente =
                dao.buscarPorCodigo(videojuego.getCodigo());

        if (existente == null) {
            throw new IllegalArgumentException(
                    "El videojuego no existe");
        }

        dao.actualizar(videojuego);
    }

    public void eliminar(String codigo) throws SQLException {

        Videojuego videojuego = dao.buscarPorCodigo(codigo);

        if (videojuego == null) {
            throw new IllegalArgumentException(
                    "El videojuego no existe");
        }

        dao.eliminar(codigo);
    }

    public List<Videojuego> buscar(String texto)
            throws SQLException {

        if (texto == null || texto.isBlank()) {
            return listar();
        }

        String filtro = texto.trim().toLowerCase(Locale.ROOT);

        return listar().stream()
                .filter(v ->
                        v.getCodigo().toLowerCase(Locale.ROOT)
                                .contains(filtro)
                                || v.getTitulo().toLowerCase(Locale.ROOT)
                                .contains(filtro)
                                || v.getProveedor().getNombre()
                                .toLowerCase(Locale.ROOT)
                                .contains(filtro)
                                || v.getProveedor().getTelefono()
                                .contains(filtro)
                                || v.getProveedor().getCorreo()
                                .toLowerCase(Locale.ROOT)
                                .contains(filtro)
                )
                .toList();
    }
}