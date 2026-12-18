package com.operators;

///Write a Java program to calculate the total and average marks of a
///  student in three subjects using arithmetic operators.
import java.util.Scanner;

public class ArirthmeticOperators1 {

	int totalmarks;

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
// ArirthmeticOperators1 a = new ArirthmeticOperators1();
		System.out.println("Enter Subject 1 Marks:");
		int sub1Marks = sc.nextInt();
		System.out.println("Enter Subject 2 Marks:");
		int sub2Marks = sc.nextInt();
		System.out.println("Enter Subject 3 Marks:");
		int sub3Marks = sc.nextInt();

		int totalMarks = sub1Marks + sub2Marks + sub3Marks;
		System.out.println("Student Total Markls :" + totalMarks);

		double avgMarks = sub1Marks + sub2Marks + sub3Marks / 3;
		System.out.println("Average Student Marks :" + avgMarks);
	}

}
