package com.loopingstatements;

import java.util.Scanner;

public class SumOfDigits {

	public static void main(String[] args) {

		int sum = 0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int n = sc.nextInt();
		for (int i = n; i > 0; i = i / 10) {

			int digit = i % 10;
			sum = sum + digit;

		}
		System.out.println("Sum of Digit :" + sum);
		sc.close();
	}

}
