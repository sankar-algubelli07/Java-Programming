
package com.pocusingconditional;

import java.util.Scanner;

public class MatrimonialPOC {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("******WELCOME TO CLUB MATRIMONIAL PROFILE MATCHING******");

		System.out.println("Enter your Full Name:");
		String name = sc.nextLine();

		System.out.println("Enter Your Age:");
		int age = sc.nextInt();

		System.out.println("ENTER YOUR EDUCATIONAL QUALIFICATION:");
		System.out.println("1. Degree");
		System.out.println("2. Post Graduation");
		System.out.println("3. Intermediate");
		int education = sc.nextInt();

		System.out.println("Enter Your Salary:");
		double sal = sc.nextDouble();

		System.out.println("Are you Employed? (1.Yes/2.No)");
		int job = sc.nextInt();

		System.out.println("Does Your Family Approve? (1.Yes/2.No)");
		int family = sc.nextInt();

		System.out.println("******PROFILE MATCHING RESULT******");

		if (age >= 21 && age <= 29) {

			if (education == 1 || education == 2) {

				if (sal >= 50000) {

					if (job == 1) {

						if (family == 1) {

							System.out.println("Congratulations!!");
							System.out.println(name);
							System.out.println("Your Profile is Matched");
							System.out.println("You are eligible for next stage");

						} else {
							System.out.println("Profile Rejected: Your family approval is required");
						}

					} else {
						System.out.println("Profile Rejected: You are Unemployed");
					}

				} else {
					System.out.println("Profile Rejected: Your salary does not meet our requirements");
				}

			} else {
				System.out.println("Profile Rejected: Minimum Degree Needed");
			}

		} else {
			System.out.println("Profile Rejected: Your age does not match our requirements");
		}

		sc.close();
	}
}
