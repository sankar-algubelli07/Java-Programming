package com.loopingstatements;

import java.util.Scanner;

public class MultiplicationTableRange {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int num = sc.nextInt();

		for (int j = 2; j <= num; j++) {
			for (int n = 1; n <= 10; n++) {

				System.out.println(j + " x " + n + " = " + n * j);

			}
			System.out.println();

		}
		sc.close();
	}

}
