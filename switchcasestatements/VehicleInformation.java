
package com.switchcasestatements;

import java.util.Scanner;

public class VehicleInformation {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		// Display vehicle menu
		System.out.println("===== VEHICLE INFORMATION =====");
		System.out.println("1. Bike");
		System.out.println("2. Car");
		System.out.println("3. Bus");
		System.out.println("4. Truck");
		System.out.println("5. Auto");

		// Get user's choice
		System.out.println("Enter your choice:");
		int choice = sc.nextInt();

		// Display vehicle information
		switch (choice) {

		case 1:
			System.out.println("Vehicle Name: Bike");
			System.out.println("Number of Wheels: 2");
			System.out.println("Usage: Personal Transportation");
			break;

		case 2:
			System.out.println("Vehicle Name: Car");
			System.out.println("Number of Wheels: 4");
			System.out.println("Usage: Family Transportation");
			break;

		case 3:
			System.out.println("Vehicle Name: Bus");
			System.out.println("Number of Wheels: 6");
			System.out.println("Usage: Public Transportation");
			break;

		case 4:
			System.out.println("Vehicle Name: Truck");
			System.out.println("Number of Wheels: 6");
			System.out.println("Usage: Goods Transportation");
			break; 
			
		case 5:
			System.out.println("Vehicle Name: Auto");
			System.out.println("Number of Wheels: 3");
			System.out.println("Usage: Passengers Transportation");

		default:
			System.out.println("Invalid Vehicle Selection");
		}

		sc.close();
	}
}
