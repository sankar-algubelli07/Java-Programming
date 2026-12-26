package com.switchcasestatements;

import java.util.Scanner;

public class Shopping {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Welcome to Sankar Shopping Mall!");

		System.out.println("Select Category:");
		System.out.println("1. Electronics");
		System.out.println("2. Clothing");

		System.out.println("Enter Category:");
		int category = sc.nextInt();

		// Outer switch: Category selection
		switch (category) {

		case 1:
			System.out.println("Available Electronics:");
			System.out.println("1. Mobile");
			System.out.println("2. Laptop");
			System.out.println("3. Headphones");

			System.out.println("Enter Product:");
			int electronicProduct = sc.nextInt();

			// Inner switch: Electronics products
			switch (electronicProduct) {

			case 1:
				System.out.println("Product Name: Mobile");
				System.out.println("Price: Rs.15000");
				break;

			case 2:
				System.out.println("Product Name: Laptop");
				System.out.println("Price: Rs.45000");
				break;

			case 3:
				System.out.println("Product Name: Headphones");
				System.out.println("Price: Rs.2000");
				break;

			default:
				System.out.println("Invalid Electronics Product.");
			}

			break;

		case 2:
			System.out.println("Available Clothing:");
			System.out.println("1. T-Shirt");
			System.out.println("2. Jeans");
			System.out.println("3. Shirt");

			System.out.println("Enter Product:");
			int clothingProduct = sc.nextInt();

			// Inner switch: Clothing products
			switch (clothingProduct) {

			case 1:
				System.out.println("Product Name: T-Shirt");
				System.out.println("Price: Rs.500");
				break;

			case 2:
				System.out.println("Product Name: Jeans");
				System.out.println("Price: Rs.1200");
				break;

			case 3:
				System.out.println("Product Name: Shirt");
				System.out.println("Price: Rs.800");
				break;

			default:
				System.out.println("Invalid Clothing Product.");
			}

			break;

		default:
			System.out.println("Invalid Category.");
		}

		System.out.println("Thank you for shopping!");

		sc.close();
	}
}