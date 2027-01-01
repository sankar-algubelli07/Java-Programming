package com.loopingstatements;

import java.util.Scanner;

public class SumOfNNumbers2 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a Number :");
		int n = sc.nextInt();

		int result = sumOfNum(n);

		System.out.println("Sum of N Numbers :" + result);
		sc.close();
	}

	static int sumOfNum(int n) {

		int sum = 0;

		for (int i = n; i >= 1; i--) {

			sum = sum + i;

		}

		return sum;
	}
}
