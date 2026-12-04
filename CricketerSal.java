package com.javaprojects;

import java.util.Scanner;

public class CricketerSal {
	double testsal;
	double odisal;
	double t20sal;

	Scanner sc = new Scanner(System.in);

	void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Cricketer Name:");
		String name = sc.nextLine();

		System.out.println("Enter Cricketer Jersy no :");
		int jersynum = sc.nextInt();

		System.out.println("Enter Cricket Format (Test / ODI / T20):");

		sc.nextLine();

		// methods calling.....
		testsal();
		odisal();
		t20sal();

		double totalsal = testsal + odisal + t20sal;

		System.out.println("********Cricketer Details**************");
		System.out.println("cricketer name is :" + name);
		System.out.println("cricketer jersy number is :" + jersynum);
		System.out.println("cricketer Test sal is :" + testsal);
		System.out.println("cricketer ODI sal is :" + odisal);
		System.out.println("cricketer T20 sal is :" + t20sal);
		System.out.println("Cricketer Total Salary is:" + totalsal);

	}

	void testsal() {
		System.out.println("Enter test format salary :");
		testsal = sc.nextDouble();
	}

	void odisal() {
		System.out.println("Enter test format salary :");
		odisal = sc.nextDouble();
	}

	void t20sal() {
		System.out.println("Enter T20 Format Salary:");
		t20sal = sc.nextDouble();

	}

}
