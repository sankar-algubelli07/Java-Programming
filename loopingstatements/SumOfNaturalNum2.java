package com.loopingstatements;

import java.util.Scanner;

public class SumOfNaturalNum2 {

	int sum = 0;

	void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter n Value :");
		int n = sc.nextInt();

		int result = sumOfNatural(1, n);
		System.out.println(result);

		sc.close();
	}

	int sumOfNatural(int s, int e) {
		for (int i = s; i <= e; i++) {
			sum = sum + i;

		}
		return sum;
	}
}
