package com.loopingstatements;
//Factorial is the multiplication of all positive integers from 1 to a given number.
import java.util.Scanner;

public class FactorialRecuression {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a number :");
		int n = sc.nextInt();
		int result = fact(n);
		System.out.println("Factorial of Given number :" + result);

	}

	static int fact(int n) {
		int fact = 1;
		if (n == 0 || n == 1) {
			return 1;

		}
		fact = n * fact(n - 1);
		return fact;
	}

}
