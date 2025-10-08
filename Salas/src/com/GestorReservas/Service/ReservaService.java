package com.GestorReservas.Service;

import com.GestorReservas.Model.Sala;
import com.GestorReservas.dao.ReservaDAO;
import com.GestorReservas.dao.ReservaDAOImpl;
import com.GestorReservas.Exception.*;
import com.GestorReservas.Model.Reserva;


import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.stream.Collectors;

public class ReservaService {
    private ReservaDAO reservaDAO = new ReservaDAOImpl();
    private SalaService salaService = new SalaService();


    public void createReservation(Reserva reserva) {
        try {
            if (reserva.getIdReserva() == null || reserva.getIdSala() == null || reserva.getFecha() == null ||
                    reserva.getHoraInicio() == null || reserva.getHoraFin() == null || reserva.getOrganizador() == null ||
                    reserva.getIdReserva().trim().isEmpty() || reserva.getIdSala().trim().isEmpty() || reserva.getOrganizador().trim().isEmpty()) {
                throw new BadRequestException("All fields are required.");
            }
            if (reserva.getHoraInicio().isAfter(reserva.getHoraFin()) || reserva.getHoraInicio().equals(reserva.getHoraFin())) {
                throw new BadRequestException("The time range is invalid.");
            }

            java.time.LocalDateTime reservaDateTime = java.time.LocalDateTime.of(reserva.getFecha(), reserva.getHoraInicio());
            if (reservaDateTime.isBefore(java.time.LocalDateTime.now())){
                throw new BadRequestException("The Date range is invalid");
            }
            if (reservaDAO.findById(reserva.getIdReserva()) != null) {
                throw new ConflictException("Reservation ID '" + reserva.getIdReserva() + "' already exists.");
            }

            Sala sala = salaService.findSalaById(reserva.getIdSala());
            if (!sala.isDisponible()) {
                throw new ConflictException("The selected room '" + sala.getNombre() + "' is not available for reservations (out of service).");
            }


            List<Reserva> existingReservations = reservaDAO.findAll();
            for (Reserva existing : existingReservations) {
                boolean sameDayAndRoom = existing.getIdSala().equals(reserva.getIdSala()) && existing.getFecha().equals(reserva.getFecha());
                if (sameDayAndRoom) {
                    boolean isOverlapping = reserva.getHoraInicio().isBefore(existing.getHoraFin()) && reserva.getHoraFin().isAfter(existing.getHoraInicio());
                    if (isOverlapping) {
                        throw new ConflictException("Time conflict for room " + reserva.getIdSala() + " on that date and time.");
                    }
                }
            }
            reservaDAO.create(reserva);
        } catch (DataAccessException e) {
            throw new ServiceException("Error in data layer while creating reservation.", e);
        }
    }

    public Reserva findReservation(String id) {
        try {
            if (id == null || id.trim().isEmpty()) {
                throw new BadRequestException("Reservation ID cannot be null or empty.");
            }
            Reserva reserva = reservaDAO.findById(id);
            if (reserva == null) {
                throw new NotFoundException("No reservation found with ID: " + id);
            }
            return reserva;
        } catch (DataAccessException e) {
            throw new ServiceException("Error in data layer while finding reservation.", e);
        }
    }

    public void cancelReservation(String id) {
        try {
            findReservation(id); // Re-uses the find method to check for existence and throw NotFoundException if needed
            reservaDAO.deleteById(id);
        } catch (DataAccessException e) {
            throw new ServiceException("Error in data layer while canceling reservation.", e);
        }
    }

    public List<Reserva> listReservations(String dateStr, String roomId) {
        try {
            List<Reserva> all = reservaDAO.findAll();

            if (dateStr != null && !dateStr.trim().isEmpty()) {
                LocalDate dateFilter = LocalDate.parse(dateStr);
                all = all.stream()
                        .filter(r -> r.getFecha().equals(dateFilter))
                        .collect(Collectors.toList());
            }

            if (roomId != null && !roomId.trim().isEmpty()) {
                all = all.stream()
                        .filter(r -> r.getIdSala().equalsIgnoreCase(roomId))
                        .collect(Collectors.toList());
            }
            return all;

        } catch (DateTimeParseException e) {
            throw new BadRequestException("Invalid date format. Please use YYYY-MM-DD.");
        } catch (DataAccessException e) {
            throw new ServiceException("Error in data layer while listing reservations.", e);
        }
    }

    public List<Reserva> findReservationsByRoomId(String roomId) {
        try {
            if (roomId == null || roomId.trim().isEmpty()) {
                throw new BadRequestException("Room ID cannot be null or empty.");
            }
            return reservaDAO.findByRoomId(roomId);
        } catch (DataAccessException e) {
            throw new ServiceException("Error in data layer while finding reservations by room.", e);
        }
    }
}