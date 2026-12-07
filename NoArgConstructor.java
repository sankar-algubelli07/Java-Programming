package com.javaprojects;

public class NoArgConstructor {
	String StudentName;
	int id;
	int age;
	String clg;
	String qualification;

	NoArgConstructor() {
		StudentName = "sanakr";
		id = 07;
		age = 21;
		clg = "AU";
		qualification = "MCA";
	}

	void details() {
		System.out.println("student name is:" + StudentName);
		System.out.println("student id is :" + id);
		System.out.println("student age is :" + age);
		System.out.println("student  college name is :" + clg);
		System.out.println("student qualification is :" + qualification);
	}

	public static void main(String[] args) {

		NoArgConstructor n = new NoArgConstructor();
		n.details();
	}

}
