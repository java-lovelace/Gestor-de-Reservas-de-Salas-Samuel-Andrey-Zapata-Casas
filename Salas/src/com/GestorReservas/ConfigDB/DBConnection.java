package com.GestorReservas.ConfigDB;

import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // --- Tus credenciales de Supabase ---
    private static final String DB_HOST = "";
    private static final String DB_PASSWORD = "";
    private static final String DB_PORT = "";
    private static final String DB_NAME = "";
    private static final String DB_USER = "";

    private static final String URL = "jdbc:postgresql://" + DB_HOST + ":" + DB_PORT + "/" + DB_NAME + "?sslmode=require";


    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, DB_USER, DB_PASSWORD);
    }

   static boolean testConnection() {
        try (Connection conn = getConnection()) {
            return conn != null && conn.isValid(2);
        } catch (SQLException e) {

            String errorMessage = "Database Connection Failed!\n\n" +
                    "Please check the following:\n" +
                    "1. Your internet connection.\n" +
                    "2. The Host and Password in DBConnection.java are correct.\n" +
                    "3. Supabase project is active and not paused.\n\n" +
                    "Error details: " + e.getMessage();
            JOptionPane.showMessageDialog(null, errorMessage, "Connection Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
}