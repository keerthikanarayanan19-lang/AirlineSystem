package com.example.flight;

import java.sql.*;

public class DBConnection {
	
	private static final String URL = "jdbc:mysql://localhost:3306/airline_db";
	private static final String USER = "root";
	private static final String PASSWORD = "admin";

	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(URL, USER, PASSWORD);
	}
}
