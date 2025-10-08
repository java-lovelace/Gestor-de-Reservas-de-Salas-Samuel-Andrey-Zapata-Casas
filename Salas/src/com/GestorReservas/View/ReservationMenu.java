package com.GestorReservas.View;

import com.GestorReservas.Controller.ReservationController;
import javax.swing.JOptionPane;

public class ReservationMenu {

    private final ReservationController controller = new ReservationController();

    public void start() {
        JOptionPane.showMessageDialog(null, "🚀 Welcome to the Room Reservation Manager!", "Welcome", JOptionPane.INFORMATION_MESSAGE);

        boolean exit = false;
        while (!exit) {
            // REQUISITO: Bloque try-catch-finally con un "finally" visible
            try {
                int choice = showMainMenu();

                switch (choice) {
                    case 0: createReservation(); break;
                    case 1: findReservation(); break;
                    case 2: controller.findReservationsByRoomId(); break;
                    case 3: listReservations(); break;
                    case 4: cancelReservation(); break;
                    case 5:
                    case JOptionPane.CLOSED_OPTION:
                        JOptionPane.showMessageDialog(null, "Exiting the system...");
                        exit = true; // Salir del bucle
                        break;
                }
            } catch (Exception e) {
                // Captura de seguridad por si algo se escapa del controlador
                JOptionPane.showMessageDialog(null, "An unexpected error occurred: " + e.getMessage(), "Fatal Error", JOptionPane.ERROR_MESSAGE);
            } finally {
                if (!exit) {
                    System.out.println("--- Operation finished. Waiting for next user action. ---");
                }
            }
        }
    }

    private int showMainMenu() {
        Object[] options = {"Create Reservation", "Find Reservation", "Find Reservations by Room","List Reservations", "Cancel Reservation", "Exit"};
        return JOptionPane.showOptionDialog(null,
                "Please select an option:",
                "Reservation Manager Menu",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]);
    }

    private void createReservation() {
        String id = JOptionPane.showInputDialog("Enter Reservation ID (e.g., R001):");
        String roomId = JOptionPane.showInputDialog("Enter Room ID (e.g., A101):");
        String dateStr = JOptionPane.showInputDialog("Enter Date (YYYY-MM-DD):");
        String startTimeStr = JOptionPane.showInputDialog("Enter Start Time (HH:MM):");
        String endTimeStr = JOptionPane.showInputDialog("Enter End Time (HH:MM):");
        String organizer = JOptionPane.showInputDialog("Enter Organizer's Name:");

        controller.createReservation(id, roomId, dateStr, startTimeStr, endTimeStr, organizer);
    }

    private void findReservation() {
        String id = JOptionPane.showInputDialog("Enter the Reservation ID to find:");
        controller.findReservation(id);
    }

    private void cancelReservation() {
        String id = JOptionPane.showInputDialog("Enter the Reservation ID to cancel:");
        controller.cancelReservation(id);
    }

    private void listReservations() {
        String dateStr = JOptionPane.showInputDialog("Filter by date (YYYY-MM-DD) or leave empty to skip:");
        String roomId = JOptionPane.showInputDialog("Filter by Room ID or leave empty to skip:");
        controller.listReservations(dateStr, roomId);
    }
}