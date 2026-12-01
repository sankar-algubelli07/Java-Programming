package com.javaprojects;

import java.util.Scanner;

public class BillingSystem2 {

	public static void main(String[] args) {

		byte itemCount;
		double itemPrice;
		double subtotal;
		double exactDiscount;
		double finalBill;
		int discount;
		int roundedBill;
		int gradeCode;
		char grade;

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter item_count:");
		itemCount = sc.nextByte();

		System.out.println("Enter item_price:");
		itemPrice = sc.nextDouble();

		System.out.println("Enter discount:");
		discount = sc.nextInt();

		System.out.println("Enter grade:");
		grade = sc.next().charAt(0);

		// CALCULATIONS...
		subtotal = itemCount * itemPrice;

		// Widening casting
		exactDiscount = (double) discount;

		// final bill..
		finalBill = subtotal - (subtotal * exactDiscount / 100);

		// Narrowing casting..
		roundedBill = (int) finalBill;

		// converting grade char into ASCII value...
		gradeCode = (int) grade;

		// display all the data of BillingSystem.....
		System.out.println("Subtotal = " + subtotal);
		System.out.println("Exact Discount = " + exactDiscount);
		System.out.println("Final Bill = " + finalBill);
		System.out.println("Rounded Bill = " + roundedBill);
		System.out.println("Grade Code = " + gradeCode);

		sc.close();

	}

}
