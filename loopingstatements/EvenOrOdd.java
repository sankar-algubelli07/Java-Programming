package com.loopingstatements;

import java.util.Scanner;

public class EvenOrOdd {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter n value:");
		int n = sc.nextInt();
		for (int i = 0; i < n; i++) {
			if (i % 2 == 0 && i != 0) {
				System.out.println("Even Number :" + i);

			}
		}

		System.out.println("Enter n1 value:");
		int n1 = sc.nextInt();
		for (int j = 0; j <= n1; j++) {
			if (j % 2 != 0 && j != 0) {
				System.out.println("Odd Number :" + j);
			}

		}
		sc.close();
	}

}
