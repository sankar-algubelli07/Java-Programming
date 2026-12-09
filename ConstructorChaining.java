package com.javaprojects;

public class ConstructorChaining {
	int id;
	String name;

	ConstructorChaining() {
		this(1, "sankar");// this is keyword call the parameterized constructor

		System.out.println("No-arg Constructor Calling");// 3rd executes
	}

	ConstructorChaining(int id, String name) {
		this.id = id;
		this.name = name;
		System.out.println("Parameterized constructor called");// 2nd executes

	}

	public static void main(String[] args) {

		System.out.println("main method Started");// 1st executes
		ConstructorChaining cc = new ConstructorChaining();
		System.out.println(cc.id);// 4th executes
		System.out.println(cc.name);// 5th executes..

		System.out.println("main method ended");// 6th executes..
	}

}
