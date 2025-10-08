package com.GestorReservas.dao;

import com.GestorReservas.Exception.DataAccessException;
import com.GestorReservas.Model.Sala;
import java.util.List;

public interface SalaDAO {
    Sala findById(String id) throws DataAccessException;
    List<Sala> findAll() throws DataAccessException;
}