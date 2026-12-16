package com.example.praktikum7;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {
    public static Connection get() throws SQLException {
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3309/praktikum7", "root", "");
    }
}