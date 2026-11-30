package com.javaprojects;

public class TestProject11 {
	static TestProject11 t = new TestProject11();
	static {

		System.out.println("metho1 called");
	}

	static {

		System.out.println("metho2 called");
		t.method3();
	}

	void method3() {

		System.out.println("method3 called");
		t.method4();

	}

	void method4() {

		System.out.println("method4 called");
	}

	void main() {

		System.out.println("main method started");
	}
}
