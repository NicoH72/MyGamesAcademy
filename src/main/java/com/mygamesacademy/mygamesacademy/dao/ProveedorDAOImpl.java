package com.mygamesacademy.mygamesacademy.dao;

import com.mygamesacademy.mygamesacademy.config.ConexionBD;
import com.mygamesacademy.mygamesacademy.model.Proveedor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProveedorDAOImpl implements ProveedorDAO {

    @Override
    public void agregar(Proveedor proveedor) throws SQLException {

        String sql = """
                INSERT INTO proveedor (nombre, telefono, correo)
                VALUES (?, ?, ?)
                """;

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, proveedor.getNombre());
            ps.setString(2, proveedor.getTelefono());
            ps.setString(3, proveedor.getCorreo());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    proveedor.setId(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public List<Proveedor> listar() throws SQLException {

        List<Proveedor> proveedores = new ArrayList<>();

        String sql = "SELECT * FROM proveedor ORDER BY nombre";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Proveedor proveedor = new Proveedor(
                        rs.getInt("id_proveedor"),
                        rs.getString("nombre"),
                        rs.getString("telefono"),
                        rs.getString("correo")
                );

                proveedores.add(proveedor);
            }
        }

        return proveedores;
    }

    @Override
    public Proveedor buscarPorId(int id) throws SQLException {

        String sql = """
                SELECT * FROM proveedor
                WHERE id_proveedor = ?
                """;

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Proveedor(
                            rs.getInt("id_proveedor"),
                            rs.getString("nombre"),
                            rs.getString("telefono"),
                            rs.getString("correo")
                    );
                }
            }
        }

        return null;
    }

    @Override
    public void actualizar(Proveedor proveedor) throws SQLException {

        String sql = """
                UPDATE proveedor
                SET nombre = ?, telefono = ?, correo = ?
                WHERE id_proveedor = ?
                """;

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, proveedor.getNombre());
            ps.setString(2, proveedor.getTelefono());
            ps.setString(3, proveedor.getCorreo());
            ps.setInt(4, proveedor.getId());

            ps.executeUpdate();
        }
    }

    @Override
    public void eliminar(int id) throws SQLException {

        String sql = """
                DELETE FROM proveedor
                WHERE id_proveedor = ?
                """;

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}