package com.javaprojects;

public class TestProject13 {

	static void method3() {
		method4();
		System.out.println("static block1 called");
	}

	static void method4() {
		System.out.println("sattic block2 called");
	}

	void method1() {

		System.out.println("instance block1 called");
		method3();
	}

	void method2() {
		System.out.println("instance block2 called");
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		TestProject13 t = new TestProject13();
		t.method1();
		t.method2();

	}

}
