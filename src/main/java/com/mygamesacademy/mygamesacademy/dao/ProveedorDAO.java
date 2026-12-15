package com.mygamesacademy.mygamesacademy.dao;

import com.mygamesacademy.mygamesacademy.model.Proveedor;
import java.sql.SQLException;
import java.util.List;

public interface ProveedorDAO {

    void agregar(Proveedor proveedor) throws SQLException;

    List<Proveedor> listar() throws SQLException;

    Proveedor buscarPorId(int id) throws SQLException;

    void actualizar(Proveedor proveedor) throws SQLException;

    void eliminar(int id) throws SQLException;
}