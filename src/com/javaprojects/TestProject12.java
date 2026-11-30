
package com.javaprojects;

public class TestProject12 {
	static TestProject12 t = new TestProject12();

	static void method1() {
		System.out.println("method1 called");
		method2();
	}

	static void method2() {

		t.method3();
		System.out.println("method2 called");

	}

	void method3() {

		t.method4();
		System.out.println("method3 called");

	}

	void method4() {
		System.out.println("method4 called");

	}

	// only one method call in main method...
	public static void main(String[] args) {

		System.out.println("main method called");
		method1();

	}
}
