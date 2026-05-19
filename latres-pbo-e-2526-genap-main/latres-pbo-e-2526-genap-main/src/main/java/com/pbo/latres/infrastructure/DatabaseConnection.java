/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pbo.latres.infrastructure;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Lenovo
 */
public class DatabaseConnection {

    // ── Change these to match your MySQL installation ──────────────────────
    private static final String DB_URL      = "jdbc:mysql://localhost:3306/todo_db"
                                              + "?useSSL=false&allowPublicKeyRetrieval=true"
                                              + "&serverTimezone=UTC";
    private static final String DB_USER     = "root";
    private static final String DB_PASSWORD = "";
    // ───────────────────────────────────────────────────────────────────────

    private static Connection instance;

    private DatabaseConnection() {}

    /**
     * Returns a singleton Connection, opening it on first call.
     */
    public static Connection getInstance() {
        try {
            if (instance == null || instance.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                instance = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            }
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(
                "MySQL JDBC Driver not found. Add mysql-connector-java to your classpath.", e);
        } catch (SQLException e) {
            throw new RuntimeException(
                "Cannot connect to MySQL. Check DB_URL / credentials in DatabaseConnection.java", e);
        }
        return instance;
    }
}
