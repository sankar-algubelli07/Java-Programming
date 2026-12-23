package com.switchcasestatements;

import java.util.Scanner;

public class GradeCalculator {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your grade A/B/C/D/E:");
		char grade = sc.next().charAt(0);
		grade = Character.toUpperCase(grade);
		switch (grade) {
		case 'A' -> System.out.println("Excellent");

		case 'B' -> System.out.println("Very Good");

		case 'C' -> System.out.println("Good");

		case 'D' -> System.out.println("Average");

		case 'E' -> System.out.println("Fail");

		default -> System.out.println("Enter Grade is not in the list");

		}
		sc.close();
	}

}
