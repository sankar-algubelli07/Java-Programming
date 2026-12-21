package com.operators;

import java.util.Scanner;

public class TernaryOperators1 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int a = sc.nextInt();
		String result = (a % 2 == 0) ? "num is even" : "num is odd";
		System.out.println(result);
	}

}
