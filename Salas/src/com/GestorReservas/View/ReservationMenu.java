package com.GestorReservas.View;

import com.GestorReservas.Controller.ReservationController;
import javax.swing.JOptionPane;

public class ReservationMenu {

    private final ReservationController controller = new ReservationController();

    public void start() {
        JOptionPane.showMessageDialog(null, "🚀 Welcome to the Room Reservation Manager!", "Welcome", JOptionPane.INFORMATION_MESSAGE);

        boolean exit = false;
        while (!exit) {
            try {
                // 'choice' ahora será un String con el texto de la opción, no un número
                Object choice = showMainMenu();

                // Si el usuario cierra el diálogo, 'choice' será null
                if (choice == null) {
                    exit = true;
                    JOptionPane.showMessageDialog(null, "Exiting the system...");
                    continue; // Salta al siguiente ciclo para terminar
                }

                // El switch ahora compara el texto de la opción seleccionada
                switch (choice.toString()) {
                    // --- Reservas ---
                    case "Create Reservation": controller.createReservation(); break;
                    case "Find Reservation by ID": controller.findReservation(); break;
                    case "Find Reservations by Room": controller.findReservationsByRoomId(); break;
                    case "Cancel Reservation": controller.cancelReservation(); break;
                    // --- Salas ---
                    case "Find Room by ID": controller.findSalaById(); break;
                    case "List All Rooms": controller.findAllSalas(); break;
                    // --- Salir ---
                    case "Exit":
                        JOptionPane.showMessageDialog(null, "Exiting the system...");
                        exit = true;
                        break;
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "An unexpected error occurred: " + e.getMessage(), "Fatal Error", JOptionPane.ERROR_MESSAGE);
            } finally {
                if (!exit) {
                    System.out.println("--- Operation finished. Waiting for next user action. ---");
                }
            }
        }
    }

    // --- MÉTODO MODIFICADO ---
    private Object showMainMenu() {
        Object[] options = {
                "Create Reservation",
                "Find Reservation by ID",
                "Find Reservations by Room",
                "Cancel Reservation",
                "Find Room by ID",
                "List All Rooms",
                "Exit"
        };
        // Usamos showInputDialog para crear un menú desplegable
        return JOptionPane.showInputDialog(
                null,
                "Please select an option:",
                "Reservation Manager Menu",
                JOptionPane.QUESTION_MESSAGE,
                null, // Icono por defecto
                options, // El array de opciones
                options[0] // La opción seleccionada por defecto
        );
    }
}