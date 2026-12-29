package com.loopingstatements;

import java.util.Scanner;

public class TotalDigits {

	public static void main(String[] args) {

		int count = 0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Digit :");
		long n = sc.nextInt();
		for (long i = n; i > 0; i = i / 10) {
			count++;

		}
		System.out.println("Total Digits :" + count);
		sc.close();
	}

}
