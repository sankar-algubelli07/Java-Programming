package com.javaprojects;

public class PencilPriceOperation {

	public static void main(String[] args) {

		int priceOfPencil = 7;
		int balance = 100;
	 int noofpencils = balance/priceOfPencil ;
	 
	 int remainingBalance = balance % priceOfPencil;
	 
	 System.out.println("pencil price :" + priceOfPencil);
	 System.out.println("balance :" + balance);
	 System.out.println("Number of pencils :" + noofpencils);
	 System.out.println("remaining Balance:  "  + remainingBalance );
	 
	}

}
