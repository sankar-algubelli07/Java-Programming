package com.javaprojects;

import java.util.Scanner;

public class StudentMarks {
	double marks;
	double totalMarks;
	double percentage;
	int totalMaxMarks = 500;

	void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("***************Student Results***************");
		System.out.println("Enter sub1 marks :");
		double telugu = sc.nextDouble();

		System.out.println("Enter sub2 marks :");
		double english = sc.nextDouble();

		System.out.println("Enter sub3 marks :");
		double maths = sc.nextDouble();

		System.out.println("Enter sub4 marks :");
		double social = sc.nextDouble();

		System.out.println("Enter sub5 marks :");
		double hindi = sc.nextDouble();

		// methods calling..... one by one
		calculateTotal(telugu, hindi, maths, english, social);

		// percentage method.....
		percentage();

		// check Result method calling....
		checkResult();

	}

	void calculateTotal(double telugu, double english, double maths, double social, double hindi) {
		totalMarks = telugu + english + maths + social + hindi;
	}

	void percentage() {

		percentage = (totalMarks / totalMaxMarks) * 100;
		System.out.println("percentage :" + percentage + "%");

	}

	void checkResult() {

		if (percentage >= 75) {
			System.out.println("Result : A grade");
		} else if (percentage >= 60) {
			System.out.println("Result : B grade");
		} else if (percentage >= 35) {
			System.out.println("Result : Pass");
		} else {
			System.out.println("Result : Fail");

		}

	}

}
