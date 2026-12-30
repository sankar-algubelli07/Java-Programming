package com.loopingstatements;

import java.util.Scanner;

public class PerfectNumber {

	void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int n = sc.nextInt();
		boolean falg = isPerfect(n);

		sc.close();
	}

	boolean isPerfect(int n) {
		int sum = 0;
		boolean status = false;

		for (int i = 1; i <= n / 2; i++) {
			if (n % i == 0) {
				sum = sum + i;
			}
		}
		if (sum == n) {
			System.out.println("Given number is perfect");

		} else {
			System.out.println("given number is not Perfect");
		}
		return true;

	}

}
