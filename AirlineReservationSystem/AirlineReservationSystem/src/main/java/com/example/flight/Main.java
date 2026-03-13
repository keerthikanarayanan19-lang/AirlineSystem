package com.example.flight;

import java.util.Scanner;

import com.example.flight.dao.FlightDAO;
import com.example.flight.dao.PassengerDAO;
import com.example.flight.dao.ReservationDAO;

public class Main {

	public static void main(String[] args) {
		FlightDAO flightDAO = new FlightDAO();
		PassengerDAO passengerDAO = new PassengerDAO();
		ReservationDAO reservationDAO = new ReservationDAO();
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("1. Add Flight");
		System.out.println("2. Register Passenger");
		System.out.println("3. Book Flight");
		System.out.print("Choose: ");
		int choice = scanner.nextInt();
		
		switch(choice) {
			case 1:
				System.out.print("Flight Name: ");
				String flightName = scanner.next();
				System.out.print("source: ");
				String source = scanner.next();
				System.out.print("Destination: ");
				String destination = scanner.next();
				System.out.print("Seats: ");
				int seats = scanner.nextInt();
				flightDAO.addFlight(flightName, source, destination, seats);
				break;
			case 2:
				System.out.print("Name: ");
				String name = scanner.next();
				System.out.print("Email: ");
				String email = scanner.next();
				passengerDAO.addPassenger(name, email);
				break;
				
			case 3:
				System.out.print("Flight ID: ");
				int flightId = scanner.nextInt();
				System.out.print("Passenger ID: ");
				int passengerId = scanner.nextInt();
				reservationDAO.bookFlight(flightId, passengerId);
				break;
			default:
				System.out.println("Invalid Choice");
		}
		scanner.close();
	}

}
