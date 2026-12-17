
package com.operators;

import java.util.Scanner;

public class EvenOddBitWise {

	public static void main(String[] args) {

		// Creating Scanner object to get input from user
		Scanner sc = new Scanner(System.in);

		// Asking the user to enter a number
		System.out.println("Enter a Number:");

		// Reading the number entered by the user
		int num = sc.nextInt();

		// Checking whether the last binary bit is 0 or 1
		// & is the Bitwise AND operator
		// If the result is 0, the number is Even
		if ((num & 1) == 0) {

			// Printing Even if the condition is true
			System.out.println(num + " is Even");

		} else {

			// Printing Odd if the condition is false
			System.out.println(num + " is Odd");
		}

		// Closing Scanner object
		sc.close();
	}
}
