
package com.switchcasestatements;

import java.util.Scanner;

public class RailwayTicketStatus {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		// Welcome message
		System.out.println("🙏 Welcome to Indian Railways 🙏");

		String choice = "y";

		// Loop continues until the user enters no
		while (choice.equals("y")) {

			System.out.println("\nEnter Your Ticket Status Code:");
			System.out.println("1. Confirmed (CNF)");
			System.out.println("2. RAC");
			System.out.println("3. Waiting List (WL)");
			System.out.println("4. Chart Prepared");
			System.out.println("5. Ticket Cancelled");
			System.out.println("6. Train Delayed");
			System.out.println("7. Train Rescheduled");
			System.out.println("8. Train Departed");

			int code = sc.nextInt();

			// Identify ticket status using switch
			switch (code) {

			case 1:
				System.out.println("Ticket Status: Confirmed (CNF)");
				break;

			case 2:
				System.out.println("Ticket Status: RAC");
				break;

			case 3:
				System.out.println("Ticket Status: Waiting List (WL)");
				break;

			case 4:
				System.out.println("Ticket Status: Chart Prepared");
				break;

			case 5:
				System.out.println("Ticket Status: Ticket Cancelled");
				break;

			case 6:
				System.out.println("Train Status: Train Delayed");
				break;

			case 7:
				System.out.println("Train Status: Train Rescheduled");
				break;

			case 8:
				System.out.println("Train Status: Train Departed");
				break;

			default:
				System.out.println("Invalid Ticket Status Code");
			}

			// Ask the user whether to continue
			System.out.println("\nDo you want to check another ticket status? (y/n):");
			choice = sc.next();

			// Check user's choice
			if (choice.equals("n")) {
				System.out.println("Thank You for Using Indian Railways!");
			} else if (!choice.equals("y")) {
				System.out.println("Invalid Choice. Exiting...");
				break;
			}
		}

		sc.close();
	}
}
