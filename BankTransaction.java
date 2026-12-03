package com.javaprojects;

import java.util.Scanner;

public class BankTransaction {
	double balance = 20000;

	void main(String[] args) {

		System.out.println("*********Welcome to SBI bank **********");
		Scanner sc = new Scanner(System.in);

		// deposit the amount into your account....
		System.out.println("How much amount you want to deposit:");
		double amount = sc.nextDouble();
		// deposit method called...
		deposit(amount);

		System.out.println("Enter your withdraw amount :");
		double wamount = sc.nextDouble();
		// withdraw method called...
		withdraw(wamount);

	}

	void deposit(double amount) {

		if (amount > 0) {
			balance = balance + amount;
		} else {
			System.err.println("Enterd invalid amount!!");

		}
		checkBalance();

	}

	void withdraw(double amount) {
		if (amount < balance) {
			balance = balance - amount;
		} else {
			System.err.println("insuficient fund in your account!! please try again with valid amount");
		}
		checkBalance();

	}

	void checkBalance() {

		System.out.println("Current balance is :" + balance);
	}

}
