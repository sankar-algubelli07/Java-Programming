package com.loopingstatements;

///Recursion means a method calling itself repeatedly until a particular condition becomes false.
/// "Fibonacci Series is a sequence of numbers where each number is the sum of the previous two numbers.
///  It starts with 0 and 1."
import java.util.Scanner;

public class FibonacciSeriesUsingRecursion {

	static int n1 = 0;
	static int n2 = 1;

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("How Many Values to Print..?");
		int n = sc.nextInt();

		fabnocci(n);

		sc.close();
	}

	static void fabnocci(int n) {

		if (n > 0) {

			System.out.println(n1);

			int n3 = n1 + n2;

			n1 = n2;
			n2 = n3;

			fabnocci(n - 1);
		}
	}
}
