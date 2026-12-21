package com.conditional;

import java.util.Scanner;

public class ProfitOrLoss {

	public static void main(String[] args) {

		// Create Scanner object to get input from the user
		Scanner sc = new Scanner(System.in);

		// Get the cost price (buying price)
		System.out.println("Enter cost or buying price:");
		double cp = sc.nextDouble();

		// Get the selling price
		System.out.println("Enter Selling Price:");
		double sp = sc.nextDouble();

		// Check whether selling price is greater than cost price
		if (cp < sp) {

			// Executes when selling price is greater than cost price
			System.out.println("You are in profit");

		} else {

			// Executes when selling price is less than or equal to cost price
			System.out.println("You are in Loss");
		}

		// Close Scanner
		sc.close();
	}
}