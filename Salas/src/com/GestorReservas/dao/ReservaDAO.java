package com.GestorReservas.dao;

import com.GestorReservas.Exception.DataAccessException;
import com.GestorReservas.Model.Reserva;
import com.GestorReservas.Model.Sala;

import java.util.List;

public interface ReservaDAO {
    void create(Reserva reserva) throws DataAccessException;
    Reserva findById(String idReserva) throws DataAccessException;
    List<Reserva> findAll() throws DataAccessException;
    void deleteById(String idReserva) throws DataAccessException;
    List<Reserva> findByRoomId(String roomId) throws DataAccessException;
}