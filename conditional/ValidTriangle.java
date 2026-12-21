package com.conditional;

import java.util.Scanner;

public class ValidTriangle {

	public static void main(String[] args) {

		// Create Scanner object to get input from the user
		Scanner sc = new Scanner(System.in);

		// Get the first side of the triangle
		System.out.println("Enter first side of a triangle:");
		int a = sc.nextInt();

		// Get the second side of the triangle
		System.out.println("Enter second side of a triangle:");
		int b = sc.nextInt();

		// Get the third side of the triangle
		System.out.println("Enter third side of a triangle:");
		int c = sc.nextInt();

		// Check the triangle inequality rule
		if (a + b > c && b + c > a && a + c > b) {

			// Executes when all three conditions are true
			System.out.println("It is a valid Triangle");

		} else {

			// Executes when at least one condition is false
			System.out.println("It is an invalid Triangle");
		}

		// Close Scanner
		sc.close();
	}
}