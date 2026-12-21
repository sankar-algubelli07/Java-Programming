package com.operators;

import java.util.Scanner;

public class TernaryOperators3 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Marks :");
		int marks = sc.nextInt();
		String result = (marks >= 35) ? "Pass" : "Fail";
		System.out.println(result);
	}

}
