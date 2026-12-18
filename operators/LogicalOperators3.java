package com.operators;

/// Declare "a = 25, b = 15, c = 10". Using relational and logical operators,
/// check whether "a > b" and "b > c". Display the boolean result
public class LogicalOperators3 {

	public static void main(String[] args) {
		int a = 25;
		int b = 15;
		int c = 10;
//		System.out.println(a>b && b>c);
//		System.out.println(a>b || b>c);
//		System.out.println((!(a>b)));
		boolean result = (a > b) && (b > c);
		System.out.println("boolean Ressult is :" + result);

	}

}
