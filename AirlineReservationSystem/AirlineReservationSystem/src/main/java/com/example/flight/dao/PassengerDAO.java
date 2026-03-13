package com.example.flight.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.example.flight.DBConnection;

public class PassengerDAO {
	public int addPassenger(String name, String email) {
		int id = -1;
		try (Connection con = DBConnection.getConnection()) {
			String query = "INSERT INTO passenger (name, email) VALUES (?, ?)";
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, name);
			ps.setString(2, email);
			ps.executeUpdate();
			
			ResultSet rs = ps.getGeneratedKeys();
			if (rs.next()) {
				id = rs.getInt(1);
				System.out.println("Passenger registered with ID: " + id);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return id;
	}
}
