
package com.conditional;

import java.util.Scanner;

public class MovieTicketBooking {

	public static void main(String[] args) {

		String ticketCategory = "";
		double ticketPrice = 0;
		double totalAmount = 0;

		Scanner sc = new Scanner(System.in);

		// Get customer details
		System.out.println("Enter Customer Name:");
		String name = sc.nextLine();

		System.out.println("Enter Customer Age:");
		int age = sc.nextInt();

		System.out.println("Enter Number of Tickets:");
		int quantity = sc.nextInt();

		// Check age and select ticket category
		if (age < 0) {

			System.out.println("Invalid Age");

		} else if (age < 5) {

			ticketCategory = "Free Ticket";
			ticketPrice = 0;

		} else if (age <= 12) {

			ticketCategory = "Child";
			ticketPrice = 100;

		} else if (age <= 19) {

			ticketCategory = "Teen";
			ticketPrice = 150;

		} else if (age <= 59) {

			ticketCategory = "Adult";
			ticketPrice = 200;

		} else {

			ticketCategory = "Senior Citizen";
			ticketPrice = 120;

		}

		// Check ticket quantity
		if (age >= 0 && quantity <= 0) {

			System.out.println("Invalid Ticket Quantity");

		} else if (age >= 0 && quantity > 0) {

			// Calculate total ticket amount
			totalAmount = ticketPrice * quantity;

			// Display movie ticket details
			System.out.println("\n****** MOVIE TICKET DETAILS ******");

			System.out.println("Customer Name: " + name);
			System.out.println("Customer Age: " + age);
			System.out.println("Ticket Category: " + ticketCategory);
			System.out.println("Ticket Price: " + ticketPrice);
			System.out.println("Number of Tickets: " + quantity);
			System.out.println("Total Amount: " + totalAmount);
		}

		sc.close();
	}
}
