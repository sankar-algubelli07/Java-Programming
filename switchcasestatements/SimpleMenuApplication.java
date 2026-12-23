
package com.switchcasestatements;

import java.util.Scanner;

public class SimpleMenuApplication {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		// Display application menu
		System.out.println("===== SIMPLE MENU APPLICATION =====");
		System.out.println("1. Welcome Message");
		System.out.println("2. Calculate Square");
		System.out.println("3. Check Even or Odd");
		System.out.println("4. Exit");

		// Get user's choice
		System.out.println("Enter your choice:");
		int choice = sc.nextInt();

		// Perform operation based on choice
		switch (choice) {

		case 1:
			System.out.println("Welcome to Java Programming!");
			break;

		case 2:
			System.out.println("Enter a number:");
			int num = sc.nextInt();

			int square = num * num;

			System.out.println("Square of " + num + " is " + square);
			break;

		case 3:
			System.out.println("Enter a number:");
			int number = sc.nextInt();

			if (number % 2 == 0) {
				System.out.println(number + " is Even");
			} else {
				System.out.println(number + " is Odd");
			}
			break;

		case 4:
			System.out.println("Thank you! Exiting application.");
			break;

		case 5:
			System.out.println("Enter a number");
			int num1 = sc.nextInt();
			int cube = num1 * num1 * num1;
			System.out.println("cube of  " + num1 + " is " + cube);
			break;

		default:
			System.out.println("Invalid Menu Selection");
		}

		sc.close();
	}
}
