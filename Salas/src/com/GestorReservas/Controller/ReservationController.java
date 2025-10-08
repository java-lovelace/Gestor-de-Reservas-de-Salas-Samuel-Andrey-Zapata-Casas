package com.GestorReservas.Controller;

import com.GestorReservas.Exception.*;
import com.GestorReservas.Model.Reserva;
import com.GestorReservas.Service.ReservaService;

import javax.swing.JOptionPane;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;

public class ReservationController {

    private final ReservaService service = new ReservaService();

    public void createReservation(String id, String roomId, String dateStr, String startTimeStr, String endTimeStr, String organizer) {
        try {
            // Data validation and parsing is a controller/view concern
            if (id == null || roomId == null || dateStr == null || startTimeStr == null || endTimeStr == null || organizer == null) {
                return; // User cancelled an input dialog
            }

            LocalDate date;
            LocalTime startTime, endTime;
            try {
                date = LocalDate.parse(dateStr);
                startTime = LocalTime.parse(startTimeStr);
                endTime = LocalTime.parse(endTimeStr);
            } catch (DateTimeParseException | IllegalArgumentException e) {
                throw new BadRequestException("Invalid format for date or time. Use YYYY-MM-DD and HH:MM.");
            }

            Reserva newReservation = new Reserva(id, roomId, date, startTime, endTime, organizer);
            service.createReservation(newReservation);
            JOptionPane.showMessageDialog(null, "✅ Reservation created successfully (201).", "Success", JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception e) {
            handleException(e);
        }
    }


    public void findReservation(String id) {
        try {
            if (id == null || id.trim().isEmpty()) return;
            Reserva reservation = service.findReservation(id);
            JOptionPane.showMessageDialog(null, " Reservation Found:\n" + reservation.toString(), "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            handleException(e);
        }
    }

    public void cancelReservation(String id) {
        try {
            if (id == null || id.trim().isEmpty()) return;
            service.cancelReservation(id);
            JOptionPane.showMessageDialog(null, "✅ Reservation " + id + " has been cancelled.", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            handleException(e);
        }
    }

    public void listReservations(String dateStr, String roomId) {
        try {
            if (dateStr == null || roomId == null) return; // User cancelled

            List<Reserva> reservations = service.listReservations(dateStr, roomId);
            if (reservations.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No reservations found with the applied filters.", "Information", JOptionPane.INFORMATION_MESSAGE);
            } else {
                StringBuilder list = new StringBuilder("--- Reservation List ---\n\n");
                reservations.forEach(r -> list.append(r.toString()).append("\n"));
                JOptionPane.showMessageDialog(null, list.toString(), "Reservations", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            handleException(e);
        }
    }

    // Centralized exception handler for cleaner code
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


    public void findReservationsByRoomId() {
        try {
            String roomId = JOptionPane.showInputDialog("Enter the Room ID to find reservations for:");
            if (roomId == null || roomId.trim().isEmpty()) return;

            List<Reserva> reservations = service.findReservationsByRoomId(roomId);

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
}