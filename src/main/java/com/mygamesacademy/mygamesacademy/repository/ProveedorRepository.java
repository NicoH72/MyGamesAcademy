package com.mygamesacademy.mygamesacademy.repository;

import com.mygamesacademy.mygamesacademy.dao.ProveedorDAO;
import com.mygamesacademy.mygamesacademy.dao.ProveedorDAOImpl;
import com.mygamesacademy.mygamesacademy.model.Proveedor;

import java.sql.SQLException;
import java.util.List;

public class ProveedorRepository {

    private final ProveedorDAO dao;

    public ProveedorRepository() {
        this.dao = new ProveedorDAOImpl();
    }

    public void agregar(Proveedor proveedor) throws SQLException {

        if (proveedor == null) {
            throw new IllegalArgumentException(
                    "El proveedor es obligatorio");
        }

        dao.agregar(proveedor);
    }

    public List<Proveedor> listar() throws SQLException {
        return dao.listar();
    }

    public Proveedor buscarPorId(int id) throws SQLException {
        return dao.buscarPorId(id);
    }

    public void actualizar(Proveedor proveedor) throws SQLException {

        if (proveedor == null) {
            throw new IllegalArgumentException(
                    "El proveedor es obligatorio");
        }

        if (dao.buscarPorId(proveedor.getId()) == null) {
            throw new IllegalArgumentException(
                    "El proveedor no existe");
        }

        dao.actualizar(proveedor);
    }

    public void eliminar(int id) throws SQLException {

        if (dao.buscarPorId(id) == null) {
            throw new IllegalArgumentException(
                    "El proveedor no existe");
        }

        dao.eliminar(id);
    }
}