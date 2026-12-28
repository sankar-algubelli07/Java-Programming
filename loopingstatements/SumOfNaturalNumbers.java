
package com.loopingstatements;

import java.util.Scanner;

public class SumOfNaturalNumbers {

	public static void main(String[] args) {

		// Creating Scanner object to take input from user
		Scanner sc = new Scanner(System.in);

		// Asking user to enter the N value
		System.out.println("Enter n value: ");

		// Reading the N value from user
		int n = sc.nextInt();

		// Initializing sum variable with 0
		int sum = 0;

		// For loop to iterate from 1 to N
		for (int i = 1; i <= n; i++) {

			// Adding each iteration value to sum
			sum = sum + i;

		}

		// Printing the final sum of natural numbers
		System.out.println("Sum Of Natural Numbers: " + sum);

		// Closing Scanner object
		sc.close();
	}

}
