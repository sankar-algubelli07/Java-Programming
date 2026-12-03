package com.javaprojects;

import java.util.Scanner;

public class AtmMachine {

	double balance = 15000;

	void main(String[] args) {
		System.out.println("............ welecome to SBI ATM MACHINE.........");
		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		// Accept deposit amount
		System.out.println("enter the deposit amount :");
		double amount = sc.nextDouble();

		// Call deposit method
		deposit(amount);

		// Accept withdrawal amount
		System.out.println("enter your withdraw amounnt :");
		double wamount = sc.nextDouble();

		// Call withdraw method
		withdraw(wamount);

	}

	void deposit(double amount) {

		// Write your logic
		if (amount > 0) {
			balance = balance + amount;
			System.out.println("amount deposit successfully......");
		} else {
			System.out.println("enterd invalid amount");
		}

		checkBalance();
	}

	void withdraw(double amount) {

		// Write your logic
		if (amount < balance) {
			System.out.println("withdraw amount successfully....");
		} else {
			System.out.println("you enterd wrong amount :");
		}
		checkBalance();
	}

	void checkBalance() {

		// Display current balance
		System.out.println("current balance is :" + balance);

	}
}
	