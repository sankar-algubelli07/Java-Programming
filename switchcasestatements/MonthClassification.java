package com.switchcasestatements;

import java.util.Scanner;

public class MonthClassification {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter month :");
		int monthnum = sc.nextInt();
		switch (monthnum) {
		case 1:
			System.out.println("jan");
			System.out.println("jan is the winter month, in jan month we celebrate pongal");
			break;
		case 2:
			System.out.println("feb");
			System.out.println("shortest month");
			break;
		case 3:
			System.out.println("march");
			System.out.println("summer started");
			break;
		case 4:
			System.out.println("april");
			System.out.println("summer holidays month");
			break;
		case 5:
			System.out.println("may");
			System.out.println("very hot month");
			break;
		case 6:
			System.out.println("june");
			System.out.println("littel showers started");
			break;
		case 7:
			System.out.println("july");
			System.out.println("littel showers to heavy rains started");
			break;
		case 8:
			System.out.println("aug");
			System.out.println("independence day month");
			break;
		case 9:
			System.out.println("sep");
			System.out.println("in this month celebrate vinayaka chavithi");
			break;
		case 10:
			System.out.println("oct");
			System.out.println("father of the nation birthday month");
			break;
		case 11:
			System.out.println("nov");
			System.out.println("winter season started");
			break;
		case 12:
			System.out.println("dec");
			System.out.println("this is last month in the year");
		default:
			System.out.println("enter invalid month number");
		}
		sc.close();
	}

}
