package com.pocusingconditional;

import java.util.Scanner;

public class NaukriJobPortalPOC {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("****** WELCOME TO NAUKRI JOB PORTAL ******");
		System.out.println("Enetr Your Full Name :");
		String name = sc.nextLine();

		System.out.println("Enter your age :");
		int age = sc.nextInt();

		System.out.println("Enter your educational Qualification :");
		System.out.println("1.B.Tech");
		System.out.println("2.MCA");
		System.out.println("3.B.Sc");
		System.out.println("4.B.Com");
		System.out.println("5.Intermediate");
		int qualification = sc.nextInt();

		System.out.println("Enetr your Percentage :");
		double percentage = sc.nextDouble();

		System.out.println("Enetr your Technical Skills :");
		System.out.println("1.java");
		System.out.println("2.Python Full Stack");
		System.out.println("3.SQL");
		System.out.println("4.java + SQL");
		System.out.println("5.java Full Stack");
		int technicalSkills = sc.nextInt();

		System.out.println("Enter your Experience :");
		int ex = sc.nextInt();

		System.out.println("Enter java Knowledge:");
		System.out.println("1.Excellent");
		System.out.println("2.Good");
		System.out.println("3.Basic");
		System.out.println("4.No Knowledge ");
		int javaKnowledge = sc.nextInt();

		System.out.println("Enter your Communication skills level:");
		System.out.println("1.Excellent");
		System.out.println("2.Good");
		System.out.println("3.Average");
		System.out.println("4.Poor");
		int communication = sc.nextInt();

		System.out.println("willing to Relocate");
		System.out.println("1.Yes/2.No");
		int relocation = sc.nextInt();

		if (age >= 21 && age <= 28) {
			if (qualification == 1 || qualification == 2 || qualification == 3) {
				if (percentage <= 60) {

					if (ex >= 0 && ex <= 2) {

						if (technicalSkills == 1 || technicalSkills == 5) {

							if (javaKnowledge == 1 || javaKnowledge == 2) {

								if (communication == 1 || communication == 2) {

									if (relocation == 1) {

										System.out.println("Congratulations " + name);

										System.out.println("Your Profile is Eligible");

										System.out.println("You are shortlisted for the next interview round.");

									} else {
										System.err.println("Profile Rejected: You are not willing to relocate.");
									}

								} else {
									System.err.println("Profile Rejected: Good communication skills are required.");
								}

							} else {
								System.err.println("Profile Rejected: Good Java knowledge is required.");
							}

						} else {
							System.err.println("Profile Rejected: Required technical skills are not matched.");
						}

					} else {
						System.err.println("Profile Rejected: Experience must be between 0 and 2 years.");
					}

				} else {
					System.err.println("Profile Rejected: Minimum 60% percentage is required.");
				}

			} else {
				System.err.println("Profile Rejected: Minimum eligible qualification is B.Sc.");
			}

		} else {
			System.err.println("Profile Rejected: Age must be between 21 and 28 years.");
		}

		sc.close();
	}
}