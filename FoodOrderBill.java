package com.javaprojects;

import java.util.Scanner;

public class FoodOrderBill {
	String custmoername;
	String foodName;
	int quantity;
	int totalBill;
	int finalBill;
	int itemprice;
	int deliverycharge = 25;

	Scanner sc = new Scanner(System.in);

	void main(String[] args) {
		customerDetails();
		displayFoodMenu();
		selectFood();
		calculateBill();

		System.out.println("--------Final Bill--------");

		System.out.println("Customer Name: " + custmoername);
		System.out.println("Food Name: " + foodName);
		System.out.println("Quantity: " + quantity);
		System.out.println("Item Price: " + itemprice);
		System.out.println("Total Bill: " + totalBill);
		System.out.println("Delivery Charge: " + deliverycharge);
		System.out.println("Final Bill: " + finalBill);

		sc.close();
	}

	void customerDetails() {

		System.out.println("Enter custmoer name :");
		custmoername = sc.nextLine();
		System.out.println("Hi sir/Mam your order please...");
	}

	void displayFoodMenu() {
		int biryaniprice = 250;
		System.out.println("Biryani price :" + biryaniprice);
		int pizzaprice = 200;
		System.out.println("Pizza price :" + pizzaprice);
		int burgerprice = 120;
		System.out.println("Burger price :" + burgerprice);
		int mealsprice = 100;
		System.out.println("Meals price :" + mealsprice);

	}

	void selectFood() {
		System.out.println("Enter Food name:");
		foodName = sc.nextLine();

		System.out.println("Enter quantity:");
		quantity = sc.nextInt();
	}

	void calculateBill() {
		if (foodName.equals("Biryani")) {
			itemprice = 250;
		} else if (foodName.equals("Pizza")) {
			itemprice = 200;
		} else if (foodName.equals("Burger")) {
			itemprice = 120;
		} else if (foodName.equals("Meals")) {
			itemprice = 100;
		} else {
			System.out.println("Sorry, that item is not available.");
			return;
		}

		// System.out.println("--------Final Bill--------");
		totalBill = itemprice * quantity;
		// System.out.println("Total Bill :" + totalBill);
		finalBill = totalBill + deliverycharge;
		// System.out.println("Final Bill :" + finalBill);

	}

}
