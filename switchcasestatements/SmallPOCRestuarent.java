
package com.switchcasestatements;

import java.util.Scanner;

public class SmallPOCRestuarent {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("🙏🙏Welcome to JJ Hotel 🙏🙏!!");

		double gstPercentage = 10.0;
		String nyn = "";
		double totalBill = 0;

		// Main loop for selecting food categories
		do {

			System.out.println("Enter Food Category (veg / non-veg / sta / des):");
			String catg = sc.next();

			switch (catg) {

			// VEG CATEGORY
			case "veg" -> {

				String vyn = "";
				double vegTotalBill = 0;

				do {
					System.out.println("Enter Veg Food Item (vb / pb / spvb):");
					String item = sc.next();

					switch (item) {

					case "vb" -> {
						double vbPrice = 150;
						System.out.println("Veg Biryani: " + vbPrice);
						vegTotalBill = vegTotalBill + vbPrice;
					}

					case "pb" -> {
						double pbPrice = 170;
						System.out.println("Paneer Biryani: " + pbPrice);
						
						vegTotalBill = vegTotalBill + pbPrice;
					}
					case "spvb" ->{
						double spvbPrice=210;
						System.out.println("Special Veg Biryani :" +spvbPrice );
					}

					default -> System.out.println("Veg Food Item is Not Available");
					}

					System.out.println("Continue with Veg Items? Y/N");
					vyn = sc.next();

				} while (vyn.equalsIgnoreCase("y"));

				System.out.println("Total Veg Bill: " + vegTotalBill);
								totalBill = totalBill + vegTotalBill ;
			}

			// NON-VEG CATEGORY
			case "non-veg" -> {

				String nnyn = "";
				double nonVegTotalBill = 0;

				do {
					System.out.println("Enter Non-Veg Item (cb / mb):");
					String item = sc.next();

					switch (item) {

					case "cb" -> {
						double cbPrice = 210;
						System.out.println("Chicken Biryani: " + cbPrice);
						nonVegTotalBill = nonVegTotalBill + cbPrice;
					}

					case "mb" -> {
						double mbPrice = 300;
						System.out.println("Mutton Biryani: " + mbPrice);
						
						nonVegTotalBill = nonVegTotalBill + mbPrice;
					}

					default -> System.out.println("Non-Veg Food Item is Not Available");
					}

					System.out.println("Continue with Non-Veg Items? Y/N");
					nnyn = sc.next();

				} while (nnyn.equalsIgnoreCase("y"));

				System.out.println("Total Non-Veg Bill: " + nonVegTotalBill);
				
				totalBill = totalBill + nonVegTotalBill ;
			}

			// STARTERS CATEGORY
			case "sta" -> {

				String syn = "";
				double staTotalBill = 0;

				do {
					System.out.println("Enter Starter Item (vm / ch65):");
					String item = sc.next();

					switch (item) {

					case "vm" -> {
						double vmPrice = 150;
						System.out.println("Veg Manchuria: " + vmPrice);
						staTotalBill = staTotalBill + vmPrice;
					}

					case "ch65" -> {
						double ch65Price = 250;
						System.out.println("Chicken 65: " + ch65Price);
						staTotalBill = staTotalBill + ch65Price;
					}

					default -> System.out.println("Starter Item is Not Available");
					}

					System.out.println("Continue with Starter Items? Y/N");
					syn = sc.next();

				} while (syn.equalsIgnoreCase("y"));

				System.out.println("Total Starters Bill: " + staTotalBill);
				
				totalBill = totalBill + staTotalBill ;
			}

			// DESSERTS CATEGORY
			case "des" -> {

				String dyn = "";
				double desTotalBill = 0;

				do {
					System.out.println("Enter Dessert Item (ic / gj):");
					String item = sc.next();

					switch (item) {

					case "ic" -> {
						double icPrice = 80;
						System.out.println("Ice Cream: " + icPrice);
						desTotalBill = desTotalBill + icPrice;
					}

					case "gj" -> {
						double gjPrice = 100;
						System.out.println("Gulab Jamun: " + gjPrice);
						desTotalBill = desTotalBill + gjPrice;
					}

					default -> System.out.println("Dessert Item is Not Available");
					}

					System.out.println("Continue with Dessert Items? Y/N");
					dyn = sc.next();

				} while (dyn.equalsIgnoreCase("y"));

				System.out.println("Total Desserts Bill: " + desTotalBill);
			
				
				totalBill = totalBill + desTotalBill ;
			}

			// DEFAULT CATEGORY
			default -> {
				System.out.println("Food Category is Not Available");
			}

			}

			// Ask whether customer wants another category
			System.out.println("====================================");
			System.out.println("Do you want to continue with Another Category? Y/N");
			nyn = sc.next();

		} while (nyn.equalsIgnoreCase("y"));

	
		// FINAL BILL

		System.out.println("====================================");

		System.out.println("Total Food Bill: " + totalBill);

		// Calculate GST only once
		double gstAmount = (totalBill * gstPercentage) / 100;

		System.out.println("GST Percentage: " + gstPercentage + "%");

		System.out.println("GST Amount: " + gstAmount);

		// Calculate final bill
		double finalBill = totalBill + gstAmount;

		System.out.println("Your Final Bill is: " + finalBill);

		System.out.println("🙏🙏 Thank You! Visit Again 🙏🙏");

		

		sc.close();
	}
}
