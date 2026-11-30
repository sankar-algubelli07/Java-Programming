package com.javaprojects;

public class TestProject3 {

	static {

		System.out.println("static block 1");

	}

	{
		TestProject2 t = new TestProject2();
		System.out.println("instance block 1");
	}

	public static void main(String[] args) {
		System.out.println("main method started");

		System.out.println("main method ended");
	}
}
