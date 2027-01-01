package com.loopingstatements;
/// "Fibonacci Series is a sequence of numbers where each number is the sum of the previous two numbers.
///  It starts with 0 and 1."
import java.util.Scanner;

public class FibonacciSeries2 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("How Many Values to Print..?");
		int n = sc.nextInt();

		fabnocci(n);

		sc.close();

	}

	static void fabnocci(int n) {
		int n1 = 0;
		int n2 = 1;
		System.out.println("n1 =" + n1);
		System.out.println("n2 =" + n2);
		for (int i = 1; i <= n - 2; i++) {
			int n3 = n1 + n2;
			n1 = n2;
			n2 = n3;

			System.out.println(n3);
		}
	}

}
