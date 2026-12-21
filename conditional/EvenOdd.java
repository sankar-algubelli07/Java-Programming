package com.conditional;

// Given an integer, print "Even" if divisible by 2; otherwise print "Odd"

import java.util.Scanner;

public class EvenOdd {

	public static void main(String[] args) {

		// Create Scanner object to get input from the user
		Scanner sc = new Scanner(System.in);

		// Ask the user to enter a number
		System.out.println("Enter number :");

		// Read the number entered by the user
		int num = sc.nextInt();

		// Check whether the number is divisible by 2
		if (num % 2 == 0) {

			// Executes if the remainder is 0
			System.out.println("Given number is Even");

		} else {

			// Executes if the remainder is not 0
			System.out.println("Given number is Odd");
		}

		// Close Scanner
		sc.close();
	}
}