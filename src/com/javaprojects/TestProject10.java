package com.javaprojects;

public class TestProject10 {

	static TestProject10 t = new TestProject10();

	static void method1() {
		System.out.println("method1 called");

	}

	void method2() {
		System.out.println("method2 called");

	}

	void method3() {
		System.out.println("method3 called");

	}

	void method4() {

		System.out.println("method4 called");
	}

	public static void main(String[] args) {
		System.out.println("main method started");

		method1();
		t.method2();
		t.method3();
		t.method4();

		System.out.println("main method ended");
	}
}
