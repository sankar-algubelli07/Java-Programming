package com.conditional;

import java.util.Scanner;

public class GreatestOfThreeNum {

	public static void main(String[] args) {

		// Create Scanner object to get input from the user
		Scanner sc = new Scanner(System.in);

		// Get the first number
		System.out.println("Enter a value:");
		int a = sc.nextInt();

		// Get the second number
		System.out.println("Enter the second value:");
		int b = sc.nextInt();

		// Get the third number
		System.out.println("Enter the third value:");
		int c = sc.nextInt();

		// Check whether a is greater than both b and c
		if (a > b && a > c) {
			System.out.println("a value is greater than b and c");

			// Check whether b is greater than both a and c
		} else if (b > a && b > c) {
			System.out.println("b value is greater than a and c");

			// Executes when the above conditions are false
		} else {
			System.out.println("c is greater than a and b");
		}

		// Close Scanner
		sc.close();
	}
}