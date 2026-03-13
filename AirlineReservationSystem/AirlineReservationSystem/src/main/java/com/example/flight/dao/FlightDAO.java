package com.example.flight.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.example.flight.DBConnection;

public class FlightDAO {
	public void addFlight(String name, String src, String dest, int seats) {
		try (Connection con = DBConnection.getConnection()) {
			String query = "INSERT INTO flight (flight_name, source, destination, seats_available) VALUES (?, ?, ?, ?)";
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, name);
			ps.setString(2, src);
			ps.setString(3, dest);
			ps.setInt(4, seats);
			ps.executeUpdate();
			System.out.println("Flight Added Successfully");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
