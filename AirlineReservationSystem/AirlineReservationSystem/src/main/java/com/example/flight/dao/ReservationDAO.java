package com.example.flight.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.example.flight.DBConnection;

public class ReservationDAO {

	public void bookFlight(int flightId, int passengerId) {
		try (Connection con = DBConnection.getConnection()) {
			String checkSeats = "SELECT seats_available FROM flight WHERE flight_id = ?";
			PreparedStatement ps1 = con.prepareStatement(checkSeats);
			ps1.setInt(1, flightId);
			ResultSet rs = ps1.executeQuery();
			
			if (rs.next() && rs.getInt("seats_available") > 0) {
				// Book flight
				String insert = "INSERT INTO reservation (flight_id, passenger_id) VALUES (?, ?)";
				PreparedStatement ps2 = con.prepareStatement(insert);
				ps2.setInt(1, flightId);
				ps2.setInt(2, passengerId);
				ps2.executeUpdate();
				
				// Update seats
				String update = "UPDATE flight SET seats_available = seats_available - 1 WHERE flight_id = ?";
				PreparedStatement ps3 = con.prepareStatement(update);
				ps3.setInt(1, flightId);
				ps3.executeUpdate();
				System.out.println("Reservation Successful");
			} else {
				System.out.println("No seats available");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
