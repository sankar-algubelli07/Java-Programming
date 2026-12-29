package com.loopingstatements;

import java.util.Scanner;

public class ProductOfDigit {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enetr a Digit :");
		int n = sc.nextInt();
		int product = 1;
		for (int i = n; i > 0; i = i / 10) {
			int digit = i % 10;

			product = product * digit;

		}
		System.out.println("Product of digits:" + product);
		sc.close();
	}

}
