package com.conditional;

import java.util.Scanner;

public class PassFail {

	public static void main(String[] args) {

		// Create Scanner object to get input from the user
		Scanner sc = new Scanner(System.in);

		// Ask the user to enter student marks
		System.out.println("Enter student marks:");

		// Read marks entered by the user
		int marks = sc.nextInt();

		// Check whether marks are greater than or equal to 35
		if (marks >= 35) {

			// Executes when the student gets 35 or more marks
			System.out.println("Student is pass");

		} else {

			// Executes when the student gets less than 35 marks
			System.out.println("Student is fail");
		}

		// Close Scanner
		sc.close();
	}
}