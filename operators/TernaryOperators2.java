package com.operators;

import java.util.Scanner;

public class TernaryOperators2 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your  age :");
		int age = sc.nextInt();
		String result = (age > 18) ? "you are elgible for voting" : "you are not eligible for voting";
		System.out.println(result);
	}

}
