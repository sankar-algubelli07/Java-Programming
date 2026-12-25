package com.switchcasestatements;

import java.util.Scanner;

public class ElectricityBillCalculator {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Welecome to Electricity Bill Calculator");
		System.out.println("Enter Custmoer Name :");
		String name = sc.nextLine();
		System.out.println("Enter Consumed units:");
		int units = sc.nextInt();

		System.out.println("\n Select Electricity  Category :");
		System.out.println("1.Domestic");
		System.out.println("2.Commercial");
		System.out.println("3.Industrial");
		System.out.println("Enter your Choice :");
		int choice = sc.nextInt();

		int bill = switch (choice) {
		case 1 -> {
			yield units * 3;
		}
		case 2 -> {
			yield units * 7;
		}

		case 3 -> {
			yield units * 10;
		}
		default -> {
			System.out.println("Invalid Category");
			yield 0;
		}
		};
		if (choice >= 1 && choice <= 3) {

			System.out.println("\n------ Electricity Bill ------");
			System.out.println("Customer Name: " + name);
			System.out.println("Consumed Units: " + units);

			String category = switch (choice) {
			case 1 -> "Domestic";
			case 2 -> "Commercial";
			case 3 -> "Industrial";
			default -> "Invalid Category";
			};

			System.out.println("=================================");
			System.out.println("\n------ Electricity Bill ------");
			System.out.println("Customer Name: " + name);
			System.out.println("Consumed Units: " + units);
			System.out.println("Category: " + category);
			System.out.println("Total Electricity Bill: Rs." + bill);
		}
	}
}
