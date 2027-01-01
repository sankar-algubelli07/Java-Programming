package com.loopingstatements;

import java.util.Scanner;

public class FibonacciSeries1 {
	/// "Fibonacci Series is a sequence of numbers where each number is the sum of
	/// the previous two numbers. It starts with 0 and 1."
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("How Many Values To Print..?");
		int n = sc.nextInt();
		int n1 = 0;
		int n2 = 1;
		System.out.println("n1 =" + n1 + "," + "n2 =" + n2);

		for (int i = 1; i <= n - 2; i++) {
			int n3 = n1 + n2;

			System.out.println(" " + n3);
			n1 = n2;
			n2 = n3;
		}
		sc.close();

	}

}
