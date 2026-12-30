package com.loopingstatements;

import java.util.Scanner;

public class Factorial {

	static Factorial f = new Factorial();

//	public static void main(String[] args) {
//		int fact = 1;
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter a number :");
//		int n = sc.nextInt();
//
//		for (int i = 1; i <= n; i++) {
//			fact = fact * i;
//
//		}
//		System.out.println("Factorial of Given number is :" + fact);
//
//	}
//
//}
	void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	System.out.println("Enter a number :");
		int n = sc.nextInt();
		f.isPerfect(n);

		sc.close();
	}
		
		

	void isPerfect(int n) {

		int fact = 1;

		for (int i = 1; i <= n; i++) {
			fact = fact * i;
		}
		System.out.println("Given Number Factorial is :" + fact);

	}

}