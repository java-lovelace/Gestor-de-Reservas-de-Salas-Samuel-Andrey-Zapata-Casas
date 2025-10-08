package com.GestorReservas.Service;

import com.GestorReservas.Exception.DataAccessException;
import com.GestorReservas.Exception.NotFoundException;
import com.GestorReservas.Exception.ServiceException;
import com.GestorReservas.Model.Sala;
import com.GestorReservas.dao.SalaDAO;
import com.GestorReservas.dao.SalaDAOImpl;
import java.util.List;

public class SalaService {

    private final SalaDAO salaDAO = new SalaDAOImpl();

    public Sala findSalaById(String id) {
        try {
            Sala sala = salaDAO.findById(id);
            if (sala == null) {
                throw new NotFoundException("The room with ID '" + id + "' does not exist.");
            }
            return sala;
        } catch (DataAccessException e) {
            throw new ServiceException("Error in data layer while finding room.", e);
        }
    }

    public List<Sala> findAllSalas() {
        try {
            return salaDAO.findAll();
        } catch (DataAccessException e) {
            throw new ServiceException("Error in data layer while fetching all rooms.", e);
        }
    }
}