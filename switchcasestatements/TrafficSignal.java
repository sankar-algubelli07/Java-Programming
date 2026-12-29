package com.switchcasestatements;

import java.util.Scanner;

public class TrafficSignal {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Traffic Signal Color:");
		System.out.println("1.REd/2.YELLOW/3.GREEN");
		int color = sc.nextInt();

		// Convert the input into uppercase
		switch (color) {

		case 1:
			System.out.println("RED Color Indicates STOP! Do not move");
			break;

		case 2:
			System.out.println("Yellow Color Indicates WAIT! Get ready to stop");
			break;

		case 3:
			System.out.println("Green Color Indicates GO! You can move");
			break;

		default:
			System.out.println("Invalid Traffic Signal Color.");
		}

		sc.close();
	}
}