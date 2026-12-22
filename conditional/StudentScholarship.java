
package com.conditional;

import java.util.Scanner;

public class StudentScholarship {

	public static void main(String[] args) {

		double collegefee = 50000.00;
		double scholarshipPercentage = 0;
		double scholarshipAmount = 0;
		double remainingFee = 0;

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter student name:");
		String name = sc.nextLine();

		System.out.println("Enter student percentage:");
		double percentage = sc.nextDouble();

		// Check whether the percentage is valid
		if (percentage < 0 || percentage > 100) {

			System.out.println("Invalid percentage");

		} else if (percentage >= 90) {

			scholarshipPercentage = 100;
			System.out.println("Student got 100% Scholarship");

		} else if (percentage >= 80) {

			scholarshipPercentage = 50;
			System.out.println("Student got 50% Scholarship");

		} else if (percentage >= 70) {

			scholarshipPercentage = 25;
			System.out.println("Student got 25% Scholarship");

		} else if (percentage >= 60) {

			scholarshipPercentage = 10;
			System.out.println("Student got 10% Scholarship");

		} else {

			scholarshipPercentage = 0;
			System.out.println("Student is not eligible for Scholarship");

		}

		// Calculate scholarship amount
		if (percentage >= 0 && percentage <= 100) {

			scholarshipAmount = collegefee * scholarshipPercentage / 100;

			// Calculate remaining college fee
			remainingFee = collegefee - scholarshipAmount;

			// Display student details
			System.out.println("\n****** STUDENT SCHOLARSHIP DETAILS ******");

			System.out.println("Student Name: " + name);
			System.out.println("Student Percentage: " + percentage);
			System.out.println("College Fee: " + collegefee);
			System.out.println("Scholarship Percentage: " + scholarshipPercentage + "%");
			System.out.println("Scholarship Amount: " + scholarshipAmount);
			System.out.println("Remaining College Fee: " + remainingFee);
		}

		sc.close();
	}
}
