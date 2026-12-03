package com.javaprojects;

import java.util.Scanner;
// With No return type + With Parameters 
//Write a program to print your information and read the data from the Console using Scanner class....

public class GetFullName {

	void main(String[] args) {

		/// The below object is helping to read the data from the console by using
		/// pre-defined methods.
		Scanner sc = new Scanner(System.in);

		// nextLine is used to move the cursor to next line....
		//sc.nextLine();

		System.out.println("enter your first name :");
		String fn = sc.nextLine();
		System.out.println("enter your last name:");
		String ln = sc.next();

		System.out.println("enter your height :");
		float height = sc.nextFloat();

		System.out.println("enter your weight :");
		double weight = sc.nextDouble();

		System.out.println("enter your age :");
		int age = sc.nextInt();

		System.out.println("enter your gender :");
		char gender = sc.next().charAt(0);

		// calling method getFULLName.....
		getFullName(fn, ln);

		// calling gender method...
		gender(gender);

		// calling method age...
		age(age);

		// calling method heightAndWeight .....
		heightAndWeight(height, weight);

	}

	void getFullName(String fname, String lname) {

		String Fullname = fname + "  " + lname;
		System.out.println("my full name is:" + Fullname);
	}

	void gender(char gender) {
		System.out.println("my gender is :" + gender);
	}

	void age(int age) {
		System.out.println("my age is :" + age);
	}

	void heightAndWeight(float h, double w) {
		System.out.println("my height is:" + h);
		System.out.println("my weight is:" + w);
	}
}
