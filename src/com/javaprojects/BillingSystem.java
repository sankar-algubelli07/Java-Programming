package com.javaprojects;

public class BillingSystem {
	byte itemcount;
	double itemprice;
	int discount;
	char grade;
	double subtotal;
	double exact_discount;

	public static void main(String[] args) {
		BillingSystem bs = new BillingSystem();
		bs.itemcount = 10;
		bs.itemprice = 1500.50;
		bs.grade = 'A';
		bs.discount = 100;
		bs.exact_discount = 100.50;
		// 1.widening casting(implicit casting).
		byte itemcount = 10;
		double items = itemcount;
		System.out.println("items:" + items);
		double exact_discount = bs.discount;

	}

}
