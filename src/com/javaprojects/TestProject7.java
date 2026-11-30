package com.javaprojects;

public class TestProject7 {
	static TestProject7 t1 = new TestProject7();

	{
		System.out.println("instance block started");

		System.out.println("instance block ended");
	}

	static {

		System.out.println("static block1");

		System.out.println("static block2");

	}

	public static void main(String[] args) {
		System.out.println("main method started");

		System.out.println("main method ended");

		{
			System.out.println("instance block 3");

			System.out.println("instance block 4");
		}

	}

}
