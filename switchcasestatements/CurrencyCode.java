
package com.switchcasestatements;

import java.util.Scanner;

public class CurrencyCode {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("===== Currency Converter =====");
		System.out.println("INR - Indian Rupee");
		System.out.println("USD - US Dollar");
		System.out.println("EUR - Euro");
		System.out.println("JPY - Japanese Yen");

		System.out.println("Enter Currency Code:");
		String code = sc.next().toUpperCase();

		System.out.println("Enter Currency Amount:");
		double amount = sc.nextDouble();

		double inrAmount = 0;

		switch (code) {

		case "INR" -> {
			inrAmount = amount;
			System.out.println("Indian Rupees: " + inrAmount);
		}

		case "USD" -> {
			inrAmount = amount * 90;
			System.out.println("US Dollars: " + amount);
			System.out.println("Indian Rupees: " + inrAmount);
		}

		case "EUR" -> {
			inrAmount = amount * 106;
			System.out.println("Euro: " + amount);
			System.out.println("Indian Rupees: " + inrAmount);
		}

		case "JPY" -> {
			inrAmount = amount * 0.58;
			System.out.println("Japanese Yen: " + amount);
			System.out.println("Indian Rupees: " + inrAmount);
		}

		default -> System.out.println("Invalid Currency Code!");
		}

		sc.close();
	}
}
