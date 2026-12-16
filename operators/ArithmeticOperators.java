package com.operators;

///Arithmetic operators are used to perform mathematical calculations.
/// + - *  /  %
// + → Addition
// - → Subtraction
// * → Multiplication
//  / → Quotient[Division]
// % → Remainder[Modulus]
public class ArithmeticOperators {

	public static void main(String[] args) {

		// Declare two integer variables
		int a = 50;
		int b = 30;

		System.out.println("------------------------------------");

		System.out.println("To perform Arithmetic Operation");
		// To perform Addition Operation.....
		System.out.println("Addititon of two numbers:" + (a + b));
		// To perform Subtraction Operation.....
		System.out.println("Subtraction of two numbers:" + (a - b));

		// To perform Multiplication Operation.....
		System.out.println("Multiplication of two numbers:" + (a * b));

		// To perform Division Operation.....
		System.out.println("Division of two numbers:" + (a / b));

		// To perform Modulus Operation.....
		System.out.println("Modulus of two numbers:" + (a % b));

		System.out.println("------------------------------------");

	}

}
