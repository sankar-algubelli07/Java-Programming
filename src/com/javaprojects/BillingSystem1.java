package com.javaprojects;

public class BillingSystem1 {

	public static void main(String[] args) {

		// 1. Declare variables
		byte itemCount = 10;
		double itemPrice = 500.50;
		int discount = 10;
		char grade = 'A';

		// 2. Widening Casting
		double exactDiscount = discount;

		// 3. Calculate subtotal
		double subtotal = itemCount * itemPrice;

		// 4. Calculate final bill
		double finalBill = subtotal - (subtotal * exactDiscount / 100);

		// 5. Narrowing Casting double final bill into int rounded bill
		int roundedBill = (int) finalBill;

		// 6. Convert character into ASCII value
		int gradeCode = (int) grade;

		// 7. Print the results
		System.out.println("Subtotal: " + subtotal);
		System.out.println("Discount: " + exactDiscount);
		System.out.println("Final Bill: " + finalBill);
		System.out.println("Rounded Bill: " + roundedBill);
		System.out.println("Grade Code: " + gradeCode);
	}
}
