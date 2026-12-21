package com.conditional;

// Import Scanner class to take input from the user
import java.util.Scanner;

// Class declaration
public class AgeCategory {

	public static void main(String[] args) {

		// Create Scanner object to read user input
		Scanner sc = new Scanner(System.in);

		// Ask the user to enter their age
		System.out.println("Enter Age:");

		// Read age from the user
		int age = sc.nextInt();

		// Check whether age is less than or equal to 12
		if (age <= 12) {

			// Executes if age is between 0 and 12
			System.out.println("You are Child");

			// Check whether age is less than 19
			// This condition is checked only if the first condition is false
		} else if (age < 19) {

			// Executes if age is between 13 and 18
			System.out.println("You are Teenager");

			// Check whether age is less than or equal to 59
			// This condition is checked only if previous conditions are false
		} else if (age <= 59) {

			// Executes if age is between 19 and 59
			System.out.println("You are Adult");

		} else {

			// Executes if all previous conditions are false
			// Age is 60 or above
			System.out.println("You are Senior Citizen");
		}

		// Close Scanner object
		sc.close();
	}
}