package com.loopingstatements;
///Factorial is the multiplication of all positive integers from 1 to a given number.
import java.util.Scanner;

public class FactorsOfGivenNum {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter n value :");
		int n = sc.nextInt();
		System.out.println("Factors " + n + " are : ");
		for (int i = 1; i <= n; i++) {
			if (n % i == 0) {
				System.out.println(i);
			}
		}
		sc.close();
	}

}
