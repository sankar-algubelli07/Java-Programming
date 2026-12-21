package com.conditional;

import java.util.Scanner;

public class GreatestNum {

	public static void main(String[] args) {

		// Create Scanner object to get input from the user
		Scanner sc = new Scanner(System.in);

		// Get the first number
		System.out.println("Enter a value:");
		int a = sc.nextInt();

		// Get the second number
		System.out.println("Enter b value:");
		int b = sc.nextInt();

		// Check whether a is greater than b
		if (a > b) {

			// Executes when a is greater than b
			System.out.println("a value is Greatest number than b");

		} else {

			// Executes when a is less than or equal to b
			System.out.println("b value is greatest number than a");
		}

		// Close Scanner
		sc.close();
	}
}