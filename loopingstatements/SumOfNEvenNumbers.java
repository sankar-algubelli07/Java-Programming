package com.loopingstatements;

import java.util.Scanner;

public class SumOfNEvenNumbers {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter n Value :");
		int n = sc.nextInt();
		int sum = 0;

		for (int i = 0; i < n; i++) {
			if (i % 2 == 0 && i != 0) {
				System.out.println(i);
				sum = sum + i;

			}
		}
		System.out.println("Sum of Even Numbers :" + sum);

		sc.close();
	}

}
