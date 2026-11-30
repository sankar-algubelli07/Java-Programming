package com.javaprojects;

import java.util.Scanner;
public class Calculator {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enetr a value:");
		
		int a = sc.nextInt();
		System.out.println("enetr b value:");
		int b = sc.nextInt();
		System.out.println("addition:"+(a+b));
		
		
		System.out.println("enetr d value:");
		int d = sc.nextInt();
		System.out.println("enetr e value:");
		int e = sc.nextInt();
		System.out.println("sub:"+(d-e));
		
		
		System.out.println("enetr f value:");
		int f = sc.nextInt();
		System.out.println("enetr g value:");
		int g = sc.nextInt();
		System.out.println("mul:"+(f*g));
		
		
		System.out.println("enetr i value:");
		int i = sc.nextInt();
		System.out.println("enetr j value:");
		int j = sc.nextInt();
		System.out.println("div:"+(i/j));
		

	}

}
//public class Calculator {
//
//	int a = 10;
//	int b = 2;
//
//	// Addition method....
//	void addition() {
//		System.out.println("Addition: " + (a + b));
//	}
//
//	// subtraction method......
//	void subtraction() {
//		System.out.println("subtraction: " + (a - b));
//	}
//
//	// multiplication method............
//	void multiplication() {
//		System.out.println("mul: " + (a * b));
//	}
//
//	// division method............
//	void division() {
//		System.out.println("division: " + (a / b));
//	}
//
//	public static void main(String[] args) {
//		Calculator c = new Calculator();
//		c.addition();
//		c.subtraction();
//		c.multiplication();
//		c.division();
//
//	}
//
//}
