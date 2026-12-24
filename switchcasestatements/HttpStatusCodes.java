package com.switchcasestatements;

import java.util.Scanner;

public class HttpStatusCodes {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Http Codes:200,201,204,400,401," + "403,404,500,503,504");
		System.out.println("Enter Http Status codes :");
		int code = sc.nextInt();
		switch (code) {
		case 200 -> System.out.println("Ok - Request Successful");
		case 201 -> System.out.println("Created-Request Successfully");
		case 204 -> System.out.println("No content");
		case 400 -> System.out.println("Bad Request");
		case 401 -> System.out.println("Unuthorized");
		case 403 -> System.out.println("Forbidden");
		case 404 -> System.out.println();
		case 500 -> System.out.println("Internal Server Error");
		case 503 -> System.out.println("Service Unavialable");
		case 504 -> System.out.println("Gateway Timeout");

		default -> System.out.println("Invalid Http Status Code");
		}
		sc.close();
	}

}
