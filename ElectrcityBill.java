package com.javaprojects;

import java.util.Scanner;

public class ElectrcityBill {
	Scanner sc = new Scanner(System.in);

	double currentbalance = 500;
	double availablebalance;
	double remaingBalance;

	public static void main(String[] args) {
		ElectrcityBill e = new ElectrcityBill();
		e.customerDetails();
		e.balance();
		e.eleBillPaying();

	}

	void customerDetails() {
		System.out.println(".......Electercity Bill......");
		System.out.println("Enter customer name:");
		String name = sc.nextLine();
		System.out.println("Enter Custmoer num:");
		double num = sc.nextDouble();
	}

	void balance() {
		System.out.println("your current balance is :" + currentbalance);
		System.out.println("Enetr Recharge amount:");
		double rechargeamount = sc.nextDouble();

		availablebalance = currentbalance + rechargeamount;

		System.out.println("your available balance is:" + availablebalance);
	}

	void eleBillPaying() {
		System.out.println("Enter bill amount :");
		double eleBill = sc.nextDouble();

		remaingBalance = availablebalance - eleBill;
		System.out.println("Remaing balance :" + remaingBalance);

	}

}
