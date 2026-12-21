package com.operators;

// Logical operators are used to combine two or more conditions.
// They return a boolean result (true or false).

public class LogicalOperators {

	public static void main(String[] args) {

		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@");
		System.out.println("****Logical Operators****");

//		int age = 22;
//		int salary = 25000;

		// Logical AND (&&): Both conditions must be true
		System.out.println("Logical AND: " + (true && true));
		System.out.println("Logical AND: " + (false && true));// Dead code

		// Logical OR (||): At least one condition must be true
		System.out.println("Logical OR: " + (true || false));// dead code
		System.out.println("Logical OR: " + (false || true));

		// Logical NOT (!): Reverses the boolean value
		System.out.println("Logical NOT: " + (!true));

		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@");
	}
}