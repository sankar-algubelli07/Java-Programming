package com.switchcasestatements;
///1. Take a single alphabet character and 
/// check whether it is a vowel (a, e, i, o, u in both cases) or a consonant.

import java.util.Scanner;

public class VowelOrConsonant {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enetr Character :");
		char ch = sc.next().charAt(0);

		switch (ch) {
		
		case 'a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U' -> System.out.println("It is a Vowel");

		default -> {
			
			if (ch >= 'a' && ch <= 'z' || ch >= 'A' && ch <= 'Z') {
				System.out.println("it is a consonent");
			} 
			else {
				System.out.println("Enter Invalid Character");
			}

			sc.close();
		}

		}
	}
}
