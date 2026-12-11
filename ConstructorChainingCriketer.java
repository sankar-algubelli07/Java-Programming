package com.javaprojects;

public class ConstructorChainingCriketer {
	String CriketerName;
	String CricketerRole;
	String CricketerCountry;
	double CricketerSal;

	ConstructorChainingCriketer() {
		this("Virat");
		System.out.println("No-arg Constructor");

	}

	ConstructorChainingCriketer(String CriketerName) {
		this(CriketerName, "Batsman");
		System.out.println("one Arg constructor");
	}

	ConstructorChainingCriketer(String CriketerName, String CricketerRole) {
		this(CriketerName, CricketerRole, "INDIA");
		System.out.println("two Arg constructor");

	}

	ConstructorChainingCriketer(String CriketerName, String CricketerRole, String CricketerCountry) {
		this(CriketerName, CricketerRole, CricketerCountry, 5000000.00);
		System.out.println("Three Arg constructor");

	}

	ConstructorChainingCriketer(String CriketerName, String CricketerRole, String CricketerCountry,
			double CricketerSal) {

		this.CriketerName = CriketerName;
		this.CricketerRole = CricketerRole;
		this.CricketerCountry = CricketerCountry;
		this.CricketerSal = CricketerSal;
	}

	public static void main(String[] args) {

		ConstructorChainingCriketer c = new ConstructorChainingCriketer();
		c.displayCricketer();

	}

	void displayCricketer() {
		System.out.println("Cricketer Name is :" + CriketerName);
		System.out.println("Cricketer role is :" + CricketerRole);
		System.out.println("Cricketer Country is :" + CricketerCountry);
		System.out.println("Cricketer Salary is :" + CricketerSal);
	}

}
