package com.switchcasestatements;

import java.util.Scanner;

public class DayClassification {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a day :");
		int daynum=sc.nextInt();
		switch(daynum) {
		case 1:
			System.out.println("Monday");
			System.out.println("it is lazy day");
			break;
		case 2:
			System.out.println("Tuesday");
			System.out.println("not good day to work");
			break;
		case 3:
			System.out.println("Wednesday");
			System.out.println("too boring");
			break;
		case 4:
			System.out.println("thursday");
			System.out.println("littel happy on this day ");
			break;
		case 5:
			System.out.println("friday");
			System.out.println("fun friday");
			break;
		case 6:
			System.out.println("Saturday");
			System.out.println("weekend day");
			break;
		case 7: 
			System.out.println("sunday");
			System.out.println("fun day");
			break;
			
			default : System.out.println("invalid number of weekdays");
			break;
		}
		sc.close();
	}

}
