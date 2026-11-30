package com.javaprojects;

public class TestProject16 {
	int number;
	String name;
	int batch;
	String mobile;
	String collegename;
	static TestProject16 t1 = new TestProject16();

	void method1() {
		System.out.println("instance method1 calling...");
		t1.method2();
	}

	void method2() {
		System.out.println("instance method2 calling...");
		System.out.println("number is:" + t1.number);
		System.out.println("name is:" + t1.name);
		System.out.println("batch is:" + t1.batch);
		System.out.println("mobile is:" + t1.mobile);
		System.out.println("collegename is:" + t1.collegename);

	}

	static void method3() {
		// static TestProject16 t1 = new TestProject16();
		t1.number = 1;
		t1.name = "sankar";
		t1.batch = 81;
		t1.mobile = "7569079972";
		t1.collegename = "AU";

		System.out.println("satatic method3 calling... ");
		t1.method1();
	}

	public static void main() {

		System.out.println("satatic method4 calling... ");
		method3();
	}

}
