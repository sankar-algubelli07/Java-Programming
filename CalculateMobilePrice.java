package com.javaprojects;

public class CalculateMobilePrice {
	int mobileprice = 15000;
	long bankBalancee = 50000L;
	float GST = 18.5F;
	double discount = 12.5;
	double totalBill;

	void main(String[] args) {
		System.out.println("main method started");

		// method calculatetotalBill called......
		calculateTotal();

		System.out.println("main method ended");

	}

	void calculateTotal() {
		double discountPercentage = discount / 100;
		System.out.println("discount percentage is :" + discountPercentage);
		double discountamount = mobileprice * discount / 100;
		System.out.println("discount ammount is :" + discountamount);

		double totalBill = (mobileprice + GST) - (discountamount);
		System.out.println("your totalBill is :" + totalBill);
		double remaingBalance = bankBalancee - totalBill;
		System.out.println("your remaing Balance is:" + remaingBalance);
	}
}
