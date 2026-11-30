package com.javaprojects;

//public class TestProject2 {
public class TestProject2 {
	static TestProject2 t = new TestProject2();

	// STATIC BLOCK...
	static {

		System.out.println("static block 1");

	}

	// INSTANCE BLOCK..
	{
		System.out.println("instance block 1");
	}

	// MAIN METHOD STARTED...
	public static void main(String[] args) {
		System.out.println("main method started");

		System.out.println("main method ended");
	}
}
