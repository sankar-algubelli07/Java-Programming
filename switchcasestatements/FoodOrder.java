package com.switchcasestatements;

import java.util.Scanner;

public class FoodOrder {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double totalPrice;
		System.out.println("1.Biryani");

		System.out.println("========== FOOD MENU ==========");
		System.out.println("1. Pizza      - Rs.200");
		System.out.println("2. Burger     - Rs.100");
		System.out.println("3. Biryani    - Rs.180");
		System.out.println("4. Sandwich   - Rs.80");

		
		System.out.println("Enter your choice :");
		int choice = sc.nextInt();

		
		int price = 0;
		String foodName = "";
		
		
		switch (choice) {

		case 1:
			System.out.println("Biryani");
			price = 200;
			break;

		case 2:
			System.out.println("Pizza");
			price = 100;
			break;

		case 3:
			System.out.println("Burger");
			price = 180;
			break;

		case 4:
			System.out.println("Sandwich");
			price = 80;
			break;

		case 5:
			System.out.println("Thanks for visiting !");
			break;

		default:
			System.out.println("Invalid Food Selection");
			break;
		}
		
		
		
		if (choice >= 1 && choice <= 4) {
			System.out.println("Enter Quantity :");
			int quantity = sc.nextInt();
			totalPrice = quantity * price;
			System.out.println("========== BILL DETAILS ==========");
			System.out.println("Selected Food: " + foodName);
			System.out.println("Price: Rs." + price);
			System.out.println("Quantity: " + quantity);
			System.out.println("Total Bill: Rs." + totalPrice);
			
			
		}
		sc.close();
	}

}
