package com.javaprojects;

public class CostructorTypes1 {
	int id;
	String name;

	CostructorTypes1() {// No-arg constructor Type....
		System.out.println("No-arg CostructorType called");
	}

	CostructorTypes1(int id, String name) {// parameterized Constructor
		System.out.println("Parameterized method called");
		this.id = id;
		this.name = name;
	}

	public static void main(String[] args) {
		System.out.println("Main method called");
		// Calling no-argument constructor....
		CostructorTypes1 ct = new CostructorTypes1();
		ct.id = 10;
		ct.name = "sankar";
		ct.dispaly();
		// Parameterized Constructor Calling...
		CostructorTypes1 ct1 = new CostructorTypes1(20, "Rahul");
		ct1.dispaly();
		System.out.println("Main Method Ended");

	}

	void dispaly() {
		System.out.println("Your Id is:" + id);
		System.out.println("Your name  Is :" + name);
	}
}
