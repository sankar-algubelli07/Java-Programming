package com.javaprojects;

public class TestProject9 {

	static TestProject9 t = new TestProject9();

	static void method5() {
		System.out.println("method5 called");
		method3();
	}

	void method4() {
		t.method2();
		System.out.println("method4 called");
	}

	static void method3() {
		t.method4();
		System.out.println("method3 called");
	}

	public static void main(String[] args) {
		System.out.println("main method started");

		method5();

		System.out.println("main method ended");
	}

	void method2() {
		System.out.println("method2 called");
		t.method1();
	}

	void method1() {
		System.out.println("method1 called");

	}
}