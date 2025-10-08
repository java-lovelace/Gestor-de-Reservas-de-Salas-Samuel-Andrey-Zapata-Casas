package com.GestorReservas.Controller;

import com.GestorReservas.Exception.*;
import com.GestorReservas.Model.Reserva;
import com.GestorReservas.Model.Sala;
import com.GestorReservas.Service.ReservaService;
import com.GestorReservas.Service.SalaService;
import javax.swing.JOptionPane;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;

public class ReservationController {

    private final ReservaService reservaService = new ReservaService();
    private final SalaService salaService = new SalaService();

    // --- Métodos de Reservas ---
    public void createReservation() {
        try {
            String id = JOptionPane.showInputDialog("Enter Reservation ID (e.g., R001):");
            if (id == null) return;
            String roomId = JOptionPane.showInputDialog("Enter Room ID (e.g., A101):");
            if (roomId == null) return;
            String dateStr = JOptionPane.showInputDialog("Enter Date (YYYY-MM-DD):");
            if (dateStr == null) return;
            String startTimeStr = JOptionPane.showInputDialog("Enter Start Time (HH:MM):");
            if (startTimeStr == null) return;
            String endTimeStr = JOptionPane.showInputDialog("Enter End Time (HH:MM):");
            if (endTimeStr == null) return;
            String organizer = JOptionPane.showInputDialog("Enter Organizer's Name:");
            if (organizer == null) return;

            LocalDate date = LocalDate.parse(dateStr);
            LocalTime startTime = LocalTime.parse(startTimeStr);
            LocalTime endTime = LocalTime.parse(endTimeStr);

            Reserva newReservation = new Reserva(id, roomId, date, startTime, endTime, organizer);
            reservaService.createReservation(newReservation);
            JOptionPane.showMessageDialog(null, " Reservation created successfully (201).", "Success", JOptionPane.INFORMATION_MESSAGE);

        } catch (DateTimeParseException e) {
            showError("Invalid Format", "The date or time format is incorrect. Please use YYYY-MM-DD and HH:MM.");
        } catch (Exception e) {
            handleException(e);
        }
    }

    public void findReservation() {
        try {
            String id = JOptionPane.showInputDialog("Enter the Reservation ID to find:");
            if (id == null || id.trim().isEmpty()) return;
            Reserva reservation = reservaService.findReservation(id);
            JOptionPane.showMessageDialog(null, "Reservation Found:\n" + reservation.toString(), "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            handleException(e);
        }
    }

    public void cancelReservation() {
        try {
            String id = JOptionPane.showInputDialog("Enter the Reservation ID to cancel:");
            if (id == null || id.trim().isEmpty()) return;
            reservaService.cancelReservation(id);
            JOptionPane.showMessageDialog(null, "Reservation " + id + " has been cancelled.", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            handleException(e);
        }
    }

    public void findReservationsByRoomId() {
        try {
            String roomId = JOptionPane.showInputDialog("Enter the Room ID to find reservations for:");
            if (roomId == null || roomId.trim().isEmpty()) return;
            List<Reserva> reservations = reservaService.findReservationsByRoomId(roomId);
            if (reservations.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No reservations found for room '" + roomId + "'.", "Information", JOptionPane.INFORMATION_MESSAGE);
            } else {
                StringBuilder list = new StringBuilder("--- Reservations for Room " + roomId + " ---\n\n");
                reservations.forEach(r -> list.append(r.toString()).append("\n"));
                JOptionPane.showMessageDialog(null, list.toString(), "Room Reservations", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            handleException(e);
        }
    }

    public void findSalaById() {
        try {
            String id = JOptionPane.showInputDialog("Enter the Room ID to find:");
            if (id == null || id.trim().isEmpty()) return;
            Sala sala = salaService.findSalaById(id);
            JOptionPane.showMessageDialog(null, "Room Found:\n" + sala.toString(), "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            handleException(e);
        }
    }

    public void findAllSalas() {
        try {
            List<Sala> salas = salaService.findAllSalas();
            if (salas.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No rooms found in the system.", "Information", JOptionPane.INFORMATION_MESSAGE);
            } else {
                StringBuilder list = new StringBuilder("--- Room List ---\n\n");
                salas.forEach(s -> list.append(s.toString()).append("\n"));
                JOptionPane.showMessageDialog(null, list.toString(), "All Rooms", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            handleException(e);
        }
    }

    // --- Manejador de Excepciones ---
    private void handleException(Exception e) {
        if (e instanceof BadRequestException) {
            showError("Error 400 - Bad Request", e.getMessage());
        } else if (e instanceof NotFoundException) {
            showError("Error 404 - Not Found", e.getMessage());
        } else if (e instanceof ConflictException) {
            showError("Error 409 - Conflict", e.getMessage());
        } else if (e instanceof ServiceException) {
            String cause = (e.getCause() != null) ? "\nCause: " + e.getCause().getMessage() : "";
            showError("Error 500 - Internal Server Error", e.getMessage() + cause);
        } else {
            showError("Error 500 - Unexpected Error", e.getMessage());
        }
    }

    private void showError(String title, String message) {
        JOptionPane.showMessageDialog(null, message, title, JOptionPane.ERROR_MESSAGE);
    }
}