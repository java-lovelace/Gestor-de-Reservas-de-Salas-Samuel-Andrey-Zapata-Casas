package com.GestorReservas.dao;

import com.GestorReservas.ConfigDB.DBConnection;
import com.GestorReservas.Exception.DataAccessException;
import com.GestorReservas.Model.Reserva;
import com.GestorReservas.Model.Sala;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReservaDAOImpl implements ReservaDAO {
    @Override
    public void create(Reserva reserva) throws DataAccessException {
        String sql = "INSERT INTO reservas(id_reserva, id_sala, fecha, hora_inicio, hora_fin, organizador) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, reserva.getIdReserva());
            pstmt.setString(2, reserva.getIdSala());
            pstmt.setDate(3, Date.valueOf(reserva.getFecha()));
            pstmt.setTime(4, Time.valueOf(reserva.getHoraInicio()));
            pstmt.setTime(5, Time.valueOf(reserva.getHoraFin()));
            pstmt.setString(6, reserva.getOrganizador());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException("Error creating reservation in the database", e);
        }
    }

    @Override
    public Reserva findById(String idReserva) throws DataAccessException {
        String sql = "SELECT * FROM reservas WHERE id_reserva = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, idReserva);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Reserva(
                            rs.getString("id_reserva"),
                            rs.getString("id_sala"),
                            rs.getDate("fecha").toLocalDate(),
                            rs.getTime("hora_inicio").toLocalTime(),
                            rs.getTime("hora_fin").toLocalTime(),
                            rs.getString("organizador")
                    );
                }
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error finding reservation with ID: " + idReserva, e);
        }
        return null;
    }

    @Override
    public List<Reserva> findAll() throws DataAccessException {
        List<Reserva> reservations = new ArrayList<>();
        String sql = "SELECT * FROM reservas";
        try (Connection conn = DBConnection.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                reservations.add(new Reserva(
                        rs.getString("id_reserva"),
                        rs.getString("id_sala"),
                        rs.getDate("fecha").toLocalDate(),
                        rs.getTime("hora_inicio").toLocalTime(),
                        rs.getTime("hora_fin").toLocalTime(),
                        rs.getString("organizador")
                ));
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error fetching all reservations", e);
        }
        return reservations;
    }

    @Override
    public void deleteById(String idReserva) throws DataAccessException {
        String sql = "DELETE FROM reservas WHERE id_reserva = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, idReserva);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException("Error deleting reservation with ID: " + idReserva, e);
        }
    }
    // Añade este método completo a la clase
    @Override
    public List<Reserva> findByRoomId(String roomId) throws DataAccessException {
        List<Reserva> reservations = new ArrayList<>();
        String sql = "SELECT * FROM reservas WHERE id_sala = ? ORDER BY fecha, hora_inicio";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, roomId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    reservations.add(new Reserva(
                            rs.getString("id_reserva"),
                            rs.getString("id_sala"),
                            rs.getDate("fecha").toLocalDate(),
                            rs.getTime("hora_inicio").toLocalTime(),
                            rs.getTime("hora_fin").toLocalTime(),
                            rs.getString("organizador")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error finding reservations for room ID: " + roomId, e);
        }
        return reservations;
    }

}