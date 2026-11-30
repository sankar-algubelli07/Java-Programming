package com.javaprojects;

public class TestProject5 {

	static {
		TestProject5 t = new TestProject5();
		System.out.println("static block 1");

	}

	{

		System.out.println("instance block 1");
		TestProject5 t = new TestProject5();
	}

	public static void main(String[] args) {

		System.out.println("main method started");

		System.out.println("main method ended");
	}
}
