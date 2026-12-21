package com.conditional;

import java.util.Scanner;

public class EligibleOrNot {

	public static void main(String[] args) {

		// Create Scanner object to get input from the user
		Scanner sc = new Scanner(System.in);

		// Ask the user to enter their age
		System.out.println("Enter age :");

		// Read the age entered by the user
		int age = sc.nextInt();

		// Check whether the age is greater than 18
		if (age > 18) {

			// Executes when the condition is true
			System.out.println("Congratulations!!");
			System.out.println("You are Eligible for voting");

		} else {

			// Executes when the condition is false
			System.out.println("You are not Eligible for voting");
		}

		// Close the Scanner
		sc.close();
	}
}