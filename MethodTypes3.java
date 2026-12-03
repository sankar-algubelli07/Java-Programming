package com.javaprojects;

import java.util.Scanner;

// Method with no return type and parameter.....
public class MethodTypes3 {
	// Addition Operation...
	void addition(int a, int b) {
		System.out.println("Addition :" + (a + b));
	}

// subtraction operation...
	void subtraction(int a, int b) {
		System.out.println("subtraction :" + (a - b));
	}

// multiplication operation....
	void multiplication(int a, int b) {
		System.out.println("multiplication :" + (a * b));
	}

//division .operation..
	void division(int a, int b) {
		System.out.println("division :" + (a / b));
	}

// modulus operation
	void modulus(int a, int b) {
		System.out.println("modulus :" + (a % b));
	}

	public static void main(String[] args) {
		MethodTypes3 m3 = new MethodTypes3();

		Scanner sc = new Scanner(System.in);
		System.out.println("Eneter  a value :");
		int a = sc.nextInt();

		System.out.println("Eneter  b value :");
		int b = sc.nextInt();
		m3.addition(a, b);
		m3.subtraction(a, b);
		m3.multiplication(a, b);
		m3.modulus(a, b);
		// m3.division(a, b);

		/// if statement...
		if (b != 0) {
			m3.division(a, b);
		} else {
			System.out.println("Division is not possible by Zero");
		}

	}

}
