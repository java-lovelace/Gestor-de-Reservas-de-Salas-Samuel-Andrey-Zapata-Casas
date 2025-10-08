package com.GestorReservas.Model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Reserva {
    private String idReserva;
    private String idSala;
    private LocalDate fecha;
    private LocalTime horaInicio;
    private LocalTime horaFin;
    private String organizador;

    public Reserva(String idReserva, String idSala, LocalDate fecha, LocalTime horaInicio, LocalTime horaFin, String organizador) {
        this.idReserva = idReserva;
        this.idSala = idSala;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.organizador = organizador;
    }

    // Getters and Setters remain the same...
    public String getIdReserva() { return idReserva; }
    public void setIdReserva(String idReserva) { this.idReserva = idReserva; }
    public String getIdSala() { return idSala; }
    public void setIdSala(String idSala) { this.idSala = idSala; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public LocalTime getHoraInicio() { return horaInicio; }
    public void setHoraInicio(LocalTime horaInicio) { this.horaInicio = horaInicio; }
    public LocalTime getHoraFin() { return horaFin; }
    public void setHoraFin(LocalTime horaFin) { this.horaFin = horaFin; }
    public String getOrganizador() { return organizador; }
    public void setOrganizador(String organizador) { this.organizador = organizador; }

    @Override
    public String toString() {
        return "--- Reservation ---" + '\n' +
                "ID='" + idReserva + '\n' +
                ", Room='" + idSala + '\n' +
                ", Date=" + fecha + '\n' +
                ", From=" + horaInicio + '\n' +
                ", To=" + horaFin + '\n' +
                ", Organizer='" + organizador
                ;
    }
}