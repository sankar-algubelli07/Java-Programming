package com.javaprojects;

public class TestProject17 {
	static TestProject17 t = new TestProject17();
	String name;
	int rno;
	int batch;
	String mobile;
	String college;

	static void sankar() {
		t.name = "siva";
		t.rno = 4;
		t.batch = 81;
		t.mobile = "7569079972";
		t.college = "vcube";
		t.siva();
	}

	void siva() {
		System.out.println(name);
		System.out.println(rno);
		System.out.println(batch);
		System.out.println(mobile);
		System.out.println(college);
	}

	public static void main(String[] args) {
		System.out.println("well come to java");
		sankar();

	}

}
