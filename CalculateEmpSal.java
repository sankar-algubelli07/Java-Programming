package com.javaprojects;

import java.util.Scanner;

//With Return type + No Parameters .....

public class CalculateEmpSal {
	Scanner sc = new Scanner(System.in);

	void main(String[] args) {
		double basic = getBasicSal();
		double lTA = lTA();
		double hra = hra();
		double Sa = specialAllowances();
		double pf = pf();
		double fc = foodCoupons();

		double totalsal = basic + lTA + hra + Sa + pf + fc;
		System.out.println(" your total salary is:" + totalsal);
		return;
	}

	double foodCoupons() {
		System.out.println("Enter Food Coupons:");
		return sc.nextInt();

	}

	double lTA() {
		System.out.println("Enter LTA :");
		return sc.nextInt();

	}

	double specialAllowances() {
		double Sa;
		System.out.println("Enter SA :");
		Sa = sc.nextDouble();
		return Sa;
	}

	double pf() {
		double pf;
		System.out.println("enter pf amount:");
		pf = sc.nextFloat();
		return pf;
	}

	double hra() {
		double hra;
		System.out.println("Enter hra :");
		hra = sc.nextDouble();
		return hra;
	}

	double getBasicSal() {
		double basic;
		System.out.println("Enter your Basic : ");
		basic = sc.nextLong();
		return basic;
	}

}
