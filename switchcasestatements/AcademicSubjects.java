package com.switchcasestatements;

import java.util.Scanner;

public class AcademicSubjects {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Academic Year (1 or 2):");
		int year = sc.nextInt();

		System.out.println("Enter Branch (CSE/ECE):");
		String branch = sc.next().toUpperCase();

		// Outer switch: Academic Year
		switch (year) {

		case 1:

			System.out.println("First Year Subjects:");

			// Inner switch: Branch
			switch (branch) {

			case "CSE":
				System.out.println("Programming in C");
				System.out.println("Mathematics");
				System.out.println("Computer Fundamentals");
				System.out.println("Digital Logic");
				break;

			case "ECE":
				System.out.println("Engineering Mathematics");
				System.out.println("Basic Electrical Engineering");
				System.out.println("Engineering Physics");
				System.out.println("Electronic Devices");
				break;

			default:
				System.out.println("Invalid Branch.");
			}

			break;

		case 2:

			System.out.println("Second Year Subjects:");

			// Inner switch: Branch
			switch (branch) {

			case "CSE":
				System.out.println("Java Programming");
				System.out.println("Data Structures");
				System.out.println("DBMS");
				System.out.println("Operating Systems");
				break;

			case "ECE":
				System.out.println("Electronic Circuits");
				System.out.println("Signals and Systems");
				System.out.println("Network Theory");
				System.out.println("Analog Electronics");
				break;

			default:
				System.out.println("Invalid Branch.");
			}

			break;

		default:
			System.out.println("Invalid Academic Year.");
		}

		sc.close();
	}
}