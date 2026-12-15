package com.mygamesacademy.mygamesacademy.dao;

import com.mygamesacademy.mygamesacademy.model.Videojuego;
import java.sql.SQLException;
import java.util.List;

public interface VideojuegoDAO {

    void agregar(Videojuego videojuego) throws SQLException;

    List<Videojuego> listar() throws SQLException;

    Videojuego buscarPorCodigo(String codigo) throws SQLException;

    void actualizar(Videojuego videojuego) throws SQLException;

    void eliminar(String codigo) throws SQLException;
}