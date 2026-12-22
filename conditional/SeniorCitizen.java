
package com.conditional;

import java.util.Scanner;

public class SeniorCitizen {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		// Ask the user to enter their age
		System.out.println("Enter Your age:");
		int age = sc.nextInt();

		// Check whether the person is between 18 and 59
		if (age >= 18 && age <= 59) {

			// People aged 18 or above are eligible to vote
			System.out.println("You are eligible for vote");

		}

		// Check whether the person is 60 or older
		else if (age >= 60) {

			// Display senior citizen status
			System.out.println("You are Senior citizen");

			// Display senior citizen benefits eligibility
			System.out.println("You are eligible for pension");

			// Senior citizens are also eligible to vote
			System.out.println("You are eligible for vote also");

		}

		// If age is below 18
		else {

			// People below 18 are not eligible to vote
			System.out.println("You are not eligible for voting");

		}

		// Close the Scanner
		sc.close();
	}
}
