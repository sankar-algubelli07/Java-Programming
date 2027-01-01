package com.loopingstatements;

import java.util.Scanner;

public class PrimeNumber1 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int n = sc.nextInt();
		int count = 0;

		if (n <= 1) {
			System.out.println("Not a Prie Number");
		}else {
			
		for (int i = 1; i <= n; i++) {
			if (n % i == 0) {
				count++;
			}
			}
			if (count == 2) {
				
				System.out.println("Enter Number Is Prime");
			} else
				System.out.println("Enter Number Is Not Prime");
			
		}
		sc.close();
	}
}

