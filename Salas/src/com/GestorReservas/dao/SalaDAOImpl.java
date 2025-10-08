package com.GestorReservas.dao;

import com.GestorReservas.ConfigDB.DBConnection;
import com.GestorReservas.Exception.DataAccessException;
import com.GestorReservas.Model.Sala;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SalaDAOImpl implements SalaDAO {

    @Override
    public Sala findById(String id) throws DataAccessException {
        String sql = "SELECT * FROM salas WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Sala(
                            rs.getString("id"),
                            rs.getString("nombre"),
                            rs.getBoolean("disponible")
                    );
                }
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error finding room with ID: " + id, e);
        }
        return null;
    }

    @Override
    public List<Sala> findAll() throws DataAccessException {
        List<Sala> salas = new ArrayList<>();
        String sql = "SELECT * FROM salas ORDER BY id";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                salas.add(new Sala(
                        rs.getString("id"),
                        rs.getString("nombre"),
                        rs.getBoolean("disponible")
                ));
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error fetching all rooms", e);
        }
        return salas;
    }
}