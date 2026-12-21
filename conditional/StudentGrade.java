package com.conditional;

import java.util.Scanner;

public class StudentGrade {

	public static void main(String[] args) {

		// Create Scanner object to get input from the user
		Scanner sc = new Scanner(System.in);

		// Ask the user to enter student marks
		System.out.println("Enter Student Marks:");

		// Read marks entered by the user
		int marks = sc.nextInt();

		// Check whether marks are 90 or above
		if (marks >= 90) {
			System.out.println("Student grade is A");

			// Check whether marks are greater than 75
			// This condition is checked only if the first condition is false
		} else if (marks > 75) {
			System.out.println("Student grade is B");

			// Check whether marks are 60 or above
		} else if (marks >= 60) {
			System.out.println("Student grade is C");

			// Check whether marks are 35 or above
		} else if (marks >= 35) {
			System.out.println("Student grade is D");

			// Executes when all the above conditions are false
		} else {
			System.out.println("Student is Fail");
		}

		// Close Scanner
		sc.close();
	}
}