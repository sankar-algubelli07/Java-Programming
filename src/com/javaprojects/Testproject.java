package com.javaprojects;

public class Testproject {
	static int a;
	static {
		System.out.println("static method 1");
		System.out.println("static method 2");
		System.out.println("static method 3");
		System.out.println("static method 4");

	}

	public static void main(String[] args) {

		System.out.println("main method started");

	}

	static {
		System.out.println("static method 5");
		System.out.println("static method 6");

	}
}
