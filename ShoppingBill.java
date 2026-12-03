
package com.javaprojects;

import java.util.Scanner;

public class ShoppingBill {

	double price;
	double finalBill;
	double discountAmount;
	double totalBill;

	void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("*********WELECOME TO SHOPIING MALL********");
		// Enter product quantity and price for calculate the total bill....
		System.out.println("enter product price :");
		double price = sc.nextDouble();
		// sc.nextLine();

		System.out.println("enter product quantity : ");
		int quantity = sc.nextInt();

		// calculateTotalBill method called....
		calculateTotalBill(price, quantity);

		System.out.println("enter discount percentage :");
		double discount = sc.nextDouble();

		// discount method called....
		applyDiscount(discount);

		// displayBill method called....
		displayBill();

	}

	void calculateTotalBill(double price, int quantity) {
		totalBill = price * quantity;

	}

	// apply discount and calculate the  discount amount with logic
	void applyDiscount(double discount) {
		if (discount >= 0 && discount <= 100) {

			discountAmount = (totalBill * discount) / 100;

			finalBill = totalBill - discountAmount;

		} else {

			System.err.println("Invalid discount percentage!");

			finalBill = totalBill;

		}
	}

	// display bill details.....
	void displayBill() {
		System.out.println("......shopping bill details....");

		System.out.println("Total Bill: " + totalBill);

		System.out.println("Discount Amount: " + discountAmount);

		System.out.println("Final Bill: " + finalBill);

		System.out.println("**************Thank You Visit Again************");

	}

}
  