package com.conditional;

import java.util.Scanner;

public class EmployeeBonus {

	public static void main(String[] args) {

		// Create Scanner object to get input from the user
		Scanner sc = new Scanner(System.in);

		// Ask the user to enter years of experience
		System.out.println("Enter employee years of experience :");

		// Read experience from the user
		int ex = sc.nextInt();

		// Check whether experience is 10 years or more
		if (ex >= 10) {
			System.out.println("Bonus is 10000");

			// Check whether experience is 5 years or more
			// This executes only if the first condition is false
		} else if (ex >= 5) {
			System.out.println("Bonus is 5000");

			// Check whether experience is 2 years or more
			// This executes only if the above conditions are false
		} else if (ex >= 2) {
			System.out.println("Bonus is 2000");

			// Executes when all the above conditions are false
		} else {
			System.out.println("No Bonus");
		}

		// Close Scanner
		sc.close();
	}
}