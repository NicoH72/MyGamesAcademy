package com.mygamesacademy.mygamesacademy.dao;

import com.mygamesacademy.mygamesacademy.config.ConexionBD;
import com.mygamesacademy.mygamesacademy.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VideojuegoDAOImpl implements VideojuegoDAO {

    private static final String CONSULTA_BASE = """
            SELECT v.*, p.nombre, p.telefono, p.correo,
                   f.formato, f.condicion,
                   d.tamano_gb, d.tipo_licencia
            FROM videojuego v
            INNER JOIN proveedor p
                ON v.id_proveedor = p.id_proveedor
            LEFT JOIN videojuego_fisico f
                ON v.codigo = f.codigo
            LEFT JOIN videojuego_digital d
                ON v.codigo = d.codigo
            """;

    @Override
    public void agregar(Videojuego videojuego) throws SQLException {

        String sql = """
                INSERT INTO videojuego
                (codigo, titulo, plataforma, genero,
                 precio_base, stock, estado, tipo, id_proveedor)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection con = ConexionBD.conectar()) {

            con.setAutoCommit(false);

            try {

                try (PreparedStatement ps = con.prepareStatement(sql)) {

                    ps.setString(1, videojuego.getCodigo());
                    ps.setString(2, videojuego.getTitulo());
                    ps.setString(3, videojuego.getPlataforma());
                    ps.setString(4, videojuego.getGenero());
                    ps.setInt(5, videojuego.getPrecioBase());
                    ps.setInt(6, videojuego.getStock());
                    ps.setString(7, "Pendiente");
                    ps.setString(8, videojuego.getTipo());
                    ps.setInt(9, videojuego.getProveedor().getId());

                    ps.executeUpdate();
                }

                insertarSubtipo(con, videojuego);

                con.commit();

                videojuego.setEstado("Pendiente");

            } catch (SQLException | RuntimeException e) {

                con.rollback();
                throw e;
            }
        }
    }

    private void insertarSubtipo(Connection con,
                                 Videojuego videojuego)
            throws SQLException {

        if (videojuego instanceof VideojuegoFisico fisico) {

            String sql = """
                    INSERT INTO videojuego_fisico
                    (codigo, formato, condicion)
                    VALUES (?, ?, ?)
                    """;

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, fisico.getCodigo());
                ps.setString(2, fisico.getFormato());
                ps.setString(3, fisico.getCondicion());

                ps.executeUpdate();
            }

        } else if (videojuego instanceof VideojuegoDigital digital) {

            String sql = """
                    INSERT INTO videojuego_digital
                    (codigo, tamano_gb, tipo_licencia)
                    VALUES (?, ?, ?)
                    """;

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, digital.getCodigo());
                ps.setDouble(2, digital.getTamanoGB());
                ps.setString(3, digital.getTipoLicencia());

                ps.executeUpdate();
            }

        } else {
            throw new SQLException("Tipo de videojuego no valido");
        }
    }

    @Override
    public List<Videojuego> listar() throws SQLException {

        List<Videojuego> videojuegos = new ArrayList<>();

        String sql = CONSULTA_BASE + " ORDER BY v.codigo";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                videojuegos.add(convertirVideojuego(rs));
            }
        }

        return videojuegos;
    }

    @Override
    public Videojuego buscarPorCodigo(String codigo)
            throws SQLException {

        String sql = CONSULTA_BASE + " WHERE v.codigo = ?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, codigo);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return convertirVideojuego(rs);
                }
            }
        }

        return null;
    }

    private Videojuego convertirVideojuego(ResultSet rs)
            throws SQLException {

        Proveedor proveedor = new Proveedor(
                rs.getInt("id_proveedor"),
                rs.getString("nombre"),
                rs.getString("telefono"),
                rs.getString("correo")
        );

        Videojuego videojuego;

        if ("Fisico".equals(rs.getString("tipo"))) {

            videojuego = new VideojuegoFisico(
                    rs.getString("codigo"),
                    rs.getString("titulo"),
                    rs.getString("plataforma"),
                    rs.getString("genero"),
                    rs.getInt("precio_base"),
                    rs.getInt("stock"),
                    proveedor,
                    rs.getString("formato"),
                    rs.getString("condicion")
            );

        } else if ("Digital".equals(rs.getString("tipo"))) {

            videojuego = new VideojuegoDigital(
                    rs.getString("codigo"),
                    rs.getString("titulo"),
                    rs.getString("plataforma"),
                    rs.getString("genero"),
                    rs.getInt("precio_base"),
                    rs.getInt("stock"),
                    proveedor,
                    rs.getDouble("tamano_gb"),
                    rs.getString("tipo_licencia")
            );

        } else {
            throw new SQLException("Tipo de videojuego desconocido");
        }

        videojuego.setEstado(rs.getString("estado"));

        return videojuego;
    }

    @Override
    public void actualizar(Videojuego videojuego)
            throws SQLException {

        String sql = """
                UPDATE videojuego
                SET titulo = ?, plataforma = ?, genero = ?,
                    precio_base = ?, stock = ?, estado = ?,
                    tipo = ?, id_proveedor = ?
                WHERE codigo = ?
                """;

        try (Connection con = ConexionBD.conectar()) {

            con.setAutoCommit(false);

            try {

                try (PreparedStatement ps = con.prepareStatement(sql)) {

                    ps.setString(1, videojuego.getTitulo());
                    ps.setString(2, videojuego.getPlataforma());
                    ps.setString(3, videojuego.getGenero());
                    ps.setInt(4, videojuego.getPrecioBase());
                    ps.setInt(5, videojuego.getStock());
                    ps.setString(6, videojuego.getEstado());
                    ps.setString(7, videojuego.getTipo());
                    ps.setInt(8, videojuego.getProveedor().getId());
                    ps.setString(9, videojuego.getCodigo());

                    ps.executeUpdate();
                }

                eliminarSubtipos(con, videojuego.getCodigo());

                insertarSubtipo(con, videojuego);

                con.commit();

            } catch (SQLException | RuntimeException e) {

                con.rollback();
                throw e;
            }
        }
    }

    private void eliminarSubtipos(Connection con, String codigo)
            throws SQLException {

        String sqlFisico = """
                DELETE FROM videojuego_fisico
                WHERE codigo = ?
                """;

        String sqlDigital = """
                DELETE FROM videojuego_digital
                WHERE codigo = ?
                """;

        try (PreparedStatement ps = con.prepareStatement(sqlFisico)) {

            ps.setString(1, codigo);
            ps.executeUpdate();
        }

        try (PreparedStatement ps = con.prepareStatement(sqlDigital)) {

            ps.setString(1, codigo);
            ps.executeUpdate();
        }
    }

    @Override
    public void eliminar(String codigo) throws SQLException {

        String sql = """
                DELETE FROM videojuego
                WHERE codigo = ?
                """;

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, codigo);
            ps.executeUpdate();
        }
    }
}