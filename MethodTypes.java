package com.javaprojects;

//Method with no return value...  Method with parameters
public class MethodTypes {

	// Addition Operation...
	void addtition(int a, int b) {
		System.out.println("Addition :" + (a + b));
	}

	// Subtraction Operation....
	void subtraction(int a, int b) {
		System.out.println("Subtractiion :" + (a - b));

	}

	// Multiplication Operation...
	void multiplication(int a, int b) {
		System.out.println("Multiplication :" + a * b);
	}

	// Division Operation...
	void division(int a, int b) {
		System.out.println("Division :" + a / b);
	}

	void modulus(int a, int b) {
		System.out.println("Modulus :" + a % b);
	}

	public static void main(String[] args) {
		MethodTypes m = new MethodTypes();
		m.addtition(30, 40);
		m.subtraction(40, 20);
		m.multiplication(40, 2);
		m.division(40, 2);
		m.modulus(30, 7);

	}

}
