package com.loopingstatements;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a NUmber :");
		int num = sc.nextInt();
		int reverse = 0;

		for (int i = num; i > 0; i = i / 10) {
			int digit = i % 10;
			reverse = reverse * 10 + digit;

		}
		if (num == reverse) {
			System.out.println("Given Number is Palindrome");
		} else {
			System.out.println("Given Number is Not a Palindrome");
		}
		sc.close();
	}

}
