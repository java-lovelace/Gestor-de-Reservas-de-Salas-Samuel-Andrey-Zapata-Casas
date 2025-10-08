package com.GestorReservas.dao;

import com.GestorReservas.Exception.DataAccessException;
import com.GestorReservas.Model.Sala;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class SalaDAOImpl implements SalaDAO {
    private static final Map<String, Sala> salas = new ConcurrentHashMap<>();

    public SalaDAOImpl() {
        // Cargar las salas desde el CSV al iniciar
        loadSalasFromCSV();
    }

    private void loadSalasFromCSV() {
        // REQUISITO: Uso de try-with-resources para asegurar que el lector se cierre
        try (BufferedReader br = new BufferedReader(new FileReader("salas.csv"))) {
            // Se salta la línea del encabezado (header)
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == 3) {
                    Sala sala = new Sala(values[0], values[1], Boolean.parseBoolean(values[2]));
                    salas.put(sala.getId(), sala);
                }
            }
        } catch (IOException e) {
            // En una aplicación real, esto podría lanzar una excepción de inicialización
            System.err.println("Error reading salas.csv: " + e.getMessage());
        }
    }

    @Override
    public Sala findById(String id) {
        return salas.get(id);
    }

    @Override
    public List<Sala> findAll() {
        return new ArrayList<>(salas.values());
    }
}