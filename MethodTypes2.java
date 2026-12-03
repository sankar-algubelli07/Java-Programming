package com.javaprojects;

// Method without no return value.... Method with parameter...
public class MethodTypes2 {
	// Addition Operation...
	int addition(int a, int b) {
		return a + b;
	}

	// Subtraction Operation...
	int subtraction(int a, int b) {
		return a - b;
	}

	// Multiplication Operation...
	int multiplication(int a, int b) {
		return a * b;

	}

	// Division Operation...
	int division(int a, int b) {
		return a / b;
	}

	// Modulus Operation....
	int modulus(int a, int b) {
		return a % b;
	}

	public static void main(String[] args) {
		MethodTypes2 m2 = new MethodTypes2();
		System.out.println("Addition :" + m2.addition(20, 40));
		System.out.println("Subtraction :" + m2.subtraction(980, 10));
		System.out.println("Multiplication :" + m2.multiplication(3, 3));
		System.out.println("Division :" + m2.division(20, 5));
		System.out.println("Modulus :" + m2.modulus(45, 10));

	}

}
