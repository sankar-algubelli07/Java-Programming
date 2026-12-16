package com.operators;

/// Relational operators are used to compare two values. They return the result
/// as a boolean value (true or false).
public class RelationalOperators {

	public static void main(String[] args) {

		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@");
		System.out.println("****Relational Operators****");

		int a = 20;
		int b = 10;

		// Equal to (==): Checks whether both values are equal
		System.out.println("Equal to: " + (a == b));

		// Not equal to (!=): Checks whether both values are different
		System.out.println("Not equal to: " + (a != b));

		// Greater than (>): Checks whether a is greater than b
		System.out.println("Greater than: " + (a > b));

		// Less than (<): Checks whether a is less than b
		System.out.println("Less than: " + (a < b));

		// Greater than or equal to (>=)
		System.out.println("Greater than or equal to: " + (a >= b));

		// Less than or equal to (<=)
		System.out.println("Less than or equal to: " + (a <= b));

		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@");
	}
}