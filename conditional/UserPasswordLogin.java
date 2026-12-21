package com.conditional;

import java.util.Scanner;

public class UserPasswordLogin {

	public static void main(String[] args) {

		// Create Scanner object to get input from the user
		Scanner sc = new Scanner(System.in);

		// Store the correct username
		String username = "sankar";

		// Store the correct password
		String password = "sankar1234";

		// Ask the user to enter username
		System.out.println("Enter username:");
		String username1 = sc.nextLine();

		// Ask the user to enter password
		System.out.println("Enter password:");
		String password1 = sc.nextLine();

		// Check whether both username and password match
		if (username.equals(username1) && password.equals(password1)) {

			// Executes when both conditions are true
			System.out.println("User can login successfully");

		} else {

			// Executes when either username or password is incorrect
			System.out.println("Invalid username or password");
		}

		// Close Scanner
		sc.close();
	}
}