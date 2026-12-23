
package com.conditional;

import java.util.Scanner;

public class ShoppingDiscountCalculator {

	public static void main(String[] args) {

		double discountPercentage = 0;
		double discountAmount = 0;
		double finalAmount = 0;

		Scanner sc = new Scanner(System.in);

		// Get customer details
		System.out.println("Enter Customer Name:");
		String name = sc.nextLine();

		System.out.println("Enter Mobile Number:");
		long mobileNumber = sc.nextLong();

		// Get shopping amount
		System.out.println("Enter Shopping Amount:");
		double shoppingAmount = sc.nextDouble();

		// Check shopping amount and apply discount
		if (shoppingAmount <= 0) {

			System.out.println("Invalid Shopping Amount");

		} else if (shoppingAmount < 1000) {

			discountPercentage = 0;
			System.out.println("No Discount");

		} else if (shoppingAmount < 5000) {

			discountPercentage = 5;

		} else if (shoppingAmount < 10000) {

			discountPercentage = 10;

		} else if (shoppingAmount < 20000) {

			discountPercentage = 15;

		} else {

			discountPercentage = 20;

		}

		// Calculate bill only if shopping amount is valid
		if (shoppingAmount > 0) {

			// Calculate discount amount
			discountAmount = shoppingAmount * discountPercentage / 100;

			// Calculate final amount
			finalAmount = shoppingAmount - discountAmount;

			// Display shopping bill
			System.out.println("\n****** SHOPPING BILL ******");

			System.out.println("Customer Name: " + name);
			System.out.println("Mobile Number: " + mobileNumber);
			System.out.println("Shopping Amount: " + shoppingAmount);
			System.out.println("Discount Percentage: " + discountPercentage + "%");
			System.out.println("Discount Amount: " + discountAmount);
			System.out.println("Final Amount: " + finalAmount);
		}

		sc.close();
	}
}
