
package com.switchcasestatements;

import java.util.Scanner;

public class CalculatorUsingSymb {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		String yn = "";

		do {

			System.out.println("Enter a number:");
			int a = sc.nextInt();

			System.out.println("Enter another number:");
			int b = sc.nextInt();

			System.out.println("Enter a symbol for calculation + - * / %:");
			String symb = sc.next();

			switch (symb) {

			case "+" -> System.out.println("Sum: " + (a + b));

			case "-" -> System.out.println("Difference: " + (a - b));

			case "*" -> System.out.println("Product: " + (a * b));

			case "/" -> System.out.println("Quotient: " + (a / b));

			case "%" -> System.out.println("Remainder: " + (a % b));

			default -> System.out.println("Invalid symbol");

			}

			System.out.println("Do you want to continue? Enter Y for Yes or N for No:");
			yn = sc.next();

		} while (yn.equalsIgnoreCase("y"));

		System.out.println("Exit from the calculation!");

		sc.close();
	}
}
