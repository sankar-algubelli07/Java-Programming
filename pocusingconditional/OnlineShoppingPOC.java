package com.pocusingconditional;

import java.util.Scanner;

public class OnlineShoppingPOC {

	public static void main(String[] args) {

		double totalAmount;
		Scanner sc = new Scanner(System.in);

		System.out.println("****** WELCOME TO ONLINE SHOPPING ******");
		System.out.println("Enter your Full Name :");
		String name = sc.nextLine();
		System.out.println("Enter your age :");
		int age = sc.nextInt();
		System.out.println("Enter your Mobile :");
		long mobilenum = sc.nextLong();

		System.out.println("\n****** PRODUCT DETAILS ******");
		System.out.println("1.Mobile = 15000");
		System.out.println("2.Laptop = 45000");
		System.out.println("3.HeadPhones = 2000");
		System.out.println("4.SmartWatch=5000");

		System.out.println("\n Select Your Product :");
		int choice = sc.nextInt();

		String productName = "";
		int price = 0;

		if (choice == 1) {

			productName = "Mobile";
			price = 15000;

		} else if (choice == 2) {
			productName = "Laptop";
			price = 45000;

		} else if (choice == 3) {
			productName = "Headphones";
			price = 2000;

		} else if (choice == 4) {
			productName = "Smart Watch";
			price = 5000;

		} else {
			System.err.println("Invalid Product Selection!");
		}

		if (choice == 1 || choice == 2 || choice == 3 || choice == 4) {
			System.out.println("***** Product Details*****");
			System.out.println("Product Name :" + productName);
			System.out.println("Product Price: Rs." + price);

			System.out.println("Enter Product Quantity :");
			int quantity = sc.nextInt();

			if (quantity > 0) {

				totalAmount = price * quantity;

				System.out.println("\n****** ORDER DETAILS ******");
				System.out.println("Customer Name: " + name);
				System.out.println("Customer Age: " + age);
				System.out.println("Customer Mobile Number: " + mobilenum);
				System.out.println("Product Name: " + productName);
				System.out.println("Product Price: " + price);
				System.out.println("Quantity: " + quantity);
				System.out.println("Total Amount: " + totalAmount);

				// Payment Method

				System.out.println("\n****** PAYMENT METHOD DETAILS ******");
				System.out.println("1. UPI");
				System.out.println("2. Credit Card");
				System.out.println("3. Debit Card");
				System.out.println("4. Cash on Delivery");

				System.out.println("Select Payment Mode:");
				int payment = sc.nextInt();

				String paymentMode = "";

				if (payment == 1) {
					paymentMode = "UPI";

				} else if (payment == 2) {
					paymentMode = "Credit Card";

				} else if (payment == 3) {
					paymentMode = "Debit Card";

				} else if (payment == 4) {
					paymentMode = "Cash on Delivery";

				} else {
					System.err.println("Sorry, this payment mode is not available!");
				}

				if (payment >= 1 && payment <= 4) {

					// Delivery Details

					System.out.println("\n****** DELIVERY DETAILS ******");
					System.out.println("1. Home Delivery");
					System.out.println("2. Office Delivery");

					System.out.println("Select Delivery Option:");
					int delivery = sc.nextInt();

					String deliveryType = "";

					if (delivery == 1) {
						deliveryType = "Home Delivery";

					} else if (delivery == 2) {
						deliveryType = "Office Delivery";

					} else {
						System.err.println("Invalid Delivery Option!");
					}

					if (delivery == 1 || delivery == 2) {

						// Order Confirmation

						System.out.println("\n****** ORDER CONFIRMATION ******");

						System.out.println("Customer Name: " + name);
						System.out.println("Product: " + productName);
						System.out.println("Quantity: " + quantity);
						System.out.println("Product Price: " + price);
						System.out.println("Total Amount: " + totalAmount);
						System.out.println("Payment Method: " + paymentMode);
						System.out.println("Delivery: " + deliveryType);

						System.out.println("\nPayment Status: Success");
						System.out.println("Your order has been placed successfully!");
						System.out.println("Thank you for shopping with us.");

					}

				}

			} else {

				System.err.println("Quantity must be greater than zero!");

			}
		}
		sc.close();
	}
}
