package com.bankManagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
	 private static final String URL = "jdbc:mysql://localhost:8889/banque";
	    private static final String USER = "root";
	    private static final String PASSWORD = "root"; // ou ton mot de passe

	    public static Connection getConnection() throws SQLException {
	        return DriverManager.getConnection(URL, USER, PASSWORD);
	    }
}
