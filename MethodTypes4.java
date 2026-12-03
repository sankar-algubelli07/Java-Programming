package com.javaprojects;

// METHOD WITH NO RETURN VALUE AND WITHOUT PARAMETER....
public class MethodTypes4 {
	int a = 20;
	int b = 10;

	// ADDITION OPERATION...
	void add() {
		System.out.println("Addition : " + (a + b));
	}

//SUBTRACTION OPERATION...
	void sub() {
		System.out.println("Subtraction : " + (a - b));
	}

	// MULTIPLICATION OPERATION....
	void multiplication() {
		System.out.println("Multiplication : " + (a * b));
	}

// DIVISION OPERATION...
	void division() {
		System.out.println("Division : " + (a / b));
	}

// MODULUS OPERATION....
	void mod() {
		System.out.println("Modulus : " + (a % b));
	}

	public static void main(String[] args) {
		MethodTypes4 m4 = new MethodTypes4();
		m4.add();
		m4.sub();
		m4.division();
		m4.mod();

	}

}
