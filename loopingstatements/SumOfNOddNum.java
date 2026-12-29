package com.loopingstatements;

import java.util.Scanner;

public class SumOfNOddNum {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number :");
		int num = sc.nextInt();
		int sum = 0;

		for (int i = 0; i <= num; i++) {
			if (i % 2 != 0 && i != 0) {

				System.out.println(i);

				sum = sum + i;

			}
		}
		System.out.println("Sum of Odd Numbers :" + sum);
		sc.close();
	}

}
