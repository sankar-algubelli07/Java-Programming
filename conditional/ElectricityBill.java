package com.conditional;

// Import Scanner class to accept input from the user
import java.util.Scanner;

// Class declaration
public class ElectricityBill {

	public static void main(String[] args) {

		// Create Scanner object to read user input
		Scanner sc = new Scanner(System.in);

		// Ask the user to enter consumed electricity units
		System.out.println("Enter Consumed Units:");

		// Read consumed units from the user
		int units = sc.nextInt();

		// Check whether consumed units are less than or equal to 100
		if (units <= 100) {

			// Calculate the bill at ₹2 per unit
			System.out.println("Electricity Bill is:");
			System.out.println(units * 2);

			// Check whether units are between 101 and 200
			// This condition is checked only if the first condition is false
		} else if (units <= 200) {

			// Calculate the bill at ₹3 per unit
			System.out.println("Electricity Bill is:");
			System.out.println(units * 3);

			// Check whether units are between 201 and 299
		} else if (units < 300) {

			// Calculate the bill at ₹5 per unit
			System.out.println("Electricity Bill is:");
			System.out.println(units * 5);

		} else {

			// Executes when consumed units are 300 or above
			// Calculate the bill at ₹6 per unit
			System.out.println("Electricity Bill is:");
			System.out.println(units * 6);
		}

		// Close Scanner object
		sc.close();
	}
}