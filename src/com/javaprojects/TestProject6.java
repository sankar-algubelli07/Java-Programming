package com.javaprojects;

public class TestProject6 {

	static {
		TestProject6 t = new TestProject6();
		System.out.println("static block1");

		System.out.println("static block2");
	}

	{
		System.out.println("instance block 1");

		System.out.println("instance block 2");
	}

	public static void main(String[] args) {
		System.out.println("main method started");

		System.out.println("main method ended");

		{
			System.out.println("instance block 1");

			System.out.println("instance block 2");
		}

	}

}
