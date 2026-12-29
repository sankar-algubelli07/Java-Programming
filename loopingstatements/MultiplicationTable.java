package com.loopingstatements;

import java.util.Scanner;

public class MultiplicationTable {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number :");
		int n = sc.nextInt();
		for (int i = 0; i <= 10; i++) {
			if (i != 0) {
				int result = n * i;
				System.out.println(n + " x " + i + " = " + result);
			}
		}
		sc.close();
	}

}
