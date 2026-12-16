package com.operators;

// Assignment operators are used to assign values to variables
// and update their existing values.

public class AssignmentOperator {

	public static void main(String[] args) {

		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@");
		System.out.println("****Assignment Operators****");

		// Simple assignment operator (=)
		// Assigns 10 to variable a
		int a = 10;
		System.out.println("value of a is :" + a);

		// Addition assignment operator (+=)
		// b = b + 5, so 10 + 5 = 15
		int b = 10;
		b += 5;
		System.out.println("value of b is :" + b);

		// Subtraction assignment operator (-=)
		// c = c - 2, so 4 - 2 = 2
		int c = 4;
		c -= 2;
		System.out.println("value of c is :" + c);

		// Multiplication assignment operator (*=)
		// d = d * 2, so 20 * 2 = 40
		int d = 20;
		d *= 2;
		System.out.println("value of d is :" + d);

		// Division assignment operator (/=)
		// e = e / 2, so 15 / 2 = 7 (integer division)
		int e = 15;
		e /= 2;
		System.out.println("value of e is :" + e);

		// Modulus assignment operator (%=)
		// f = f % 2, so the remainder of 19 / 2 is 1
		int f = 19;
		f %= 2;
		System.out.println("value of f is :" + f);

		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@");
	}
}