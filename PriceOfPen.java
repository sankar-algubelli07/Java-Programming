package com.javaprojects;

public class PriceOfPen {

	public static void main(String[] args) {

		int priceofpen = 5;
		int amount = 100;
		int noofpens = priceofpen/amount;
		int remainingAmount = amount % priceofpen;

		System.out.println("pencil pen :" + priceofpen);
		System.out.println("Amount :" + amount);
		System.out.println("Number of pens :" + noofpens);
		System.out.println("remaining Amount:  " + remainingAmount);

	}

}
