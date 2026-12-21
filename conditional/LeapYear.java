package com.conditional;

import java.util.Scanner;

public class LeapYear {

	public static void main(String[] args) {

		// Create Scanner object to get input from the user
		Scanner sc = new Scanner(System.in);

		// Ask the user to enter a year
		System.out.println("Enter year :");

		// Read the year entered by the user
		int year = sc.nextInt();

		// Check whether the year is divisible by 400
		if (year % 400 == 0) {

			// If divisible by 400, it is a leap year
			System.out.println("Given year is Leap Year");

			// Check whether the year is divisible by 4 but not by 100
		} else if (year % 4 == 0 && year % 100 != 0) {

			// If both conditions are true, it is a leap year
			System.out.println("Given Year is Leap Year");

		} else {

			// Executes when the year is not a leap year
			System.out.println("Given year is not a Leap year");
		}

		// Close Scanner
		sc.close();
	}
}