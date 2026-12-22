
package com.conditional;

import java.util.Scanner;

public class IncomeTaxCalculator {

	public static void main(String[] args) {

		double taxPercentage = 0;
		double taxAmount = 0;
		double finalIncome = 0;

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Your Name:");
		String name = sc.nextLine();

		System.out.println("Enter Your Annual Income:");
		double annualIncome = sc.nextDouble();

		// Check annual income and select tax percentage
		if (annualIncome < 0) {

			System.out.println("Invalid Income");

		} else if (annualIncome < 250000) {

			taxPercentage = 0;

		} else if (annualIncome <= 500000) {

			taxPercentage = 5;

		} else if (annualIncome <= 1000000) {

			taxPercentage = 10;

		} else if (annualIncome <= 1500000) {

			taxPercentage = 15;

		} else {

			taxPercentage = 20;

		}

		// Calculate tax only if income is valid
		if (annualIncome >= 0) {

			// Calculate tax amount
			taxAmount = annualIncome * taxPercentage / 100;

			// Calculate final income after tax
			finalIncome = annualIncome - taxAmount;

			// Display income tax details
			System.out.println("\n****** INCOME TAX DETAILS ******");

			System.out.println("Customer Name: " + name);
			System.out.println("Annual Income: " + annualIncome);
			System.out.println("Tax Percentage: " + taxPercentage + "%");
			System.out.println("Tax Amount: " + taxAmount);
			System.out.println("Final Income After Tax: " + finalIncome);
		}

		sc.close();
	}
}
