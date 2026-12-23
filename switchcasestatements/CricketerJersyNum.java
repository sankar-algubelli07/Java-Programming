package com.switchcasestatements;

import java.util.Scanner;

public class CricketerJersyNum {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Jersy number of Cricketer :");
		int jno = sc.nextInt();
		switch (jno) {
		case 18:
			System.out.println("Virat");
			System.out.println("Greatest batsman in the world");
			break;

		case 7:
			System.out.println("MSD");
			System.out.println("Master Mind");
			break;
		case 93:
			System.out.println("Bumrah");
			System.out.println("Best Bowler in the world");
			break;
		case 45:
			System.out.println("Rohit Sharma");
			System.out.println("Hitman and mubai ka raja");
			break;
		case 1:
			System.out.println("kl Rahul");
			System.out.println("Mr.Classy");
			break;
		case 8:
			System.out.println("Jadeja");
			System.out.println("Best fielder");
			break;

		default:
			System.out.println("Sry enter jersy number is not in the list");

		}
		sc.close();
	}

}
