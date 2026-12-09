package com.javaprojects;

public class ConstructorCar {

	// Why we should keep same names ..?
	// To avoid naming conventions and provide Better Readability we should use same
	// names.
	// whenever we use same names, to store the value into current class object data
	// members we use this.
	// this is a keyword to invoke current class object data members.
	String brand;
	String Carmodel;
	double price;
	String color;
	int year;

	ConstructorCar() {
		System.out.println("No-aarg Constructor ");
		brand = "Benz";
		Carmodel = "Mercedes";
		price = 5000000.00;
		color = "white";
		year = 2025;
	}

	ConstructorCar(String brand) {
		System.out.println("one arg constructor");
		this.brand = brand;
	}

	ConstructorCar(String Carname, String Carmodel, String color, int price) {
		this.brand = brand;
		this.Carmodel = Carmodel;
		this.price = price;
		this.color = color;
		this.year = year;

	}

	public static void main(String[] args) {
		System.out.println("Main Method Started");
		ConstructorCar c1 = new ConstructorCar("KIA");
		c1.carInfo();
		ConstructorCar c = new ConstructorCar();
		c.carInfo();
	}

	void carInfo() {
		System.out.println("*********Car information********");
		System.out.println("car brand is :" + brand);
		System.out.println("car model is :" + Carmodel);
		System.out.println("car price is :" + price);
		System.out.println("car color is :" + color);
		System.out.println("car year is :" + year);

	}

}
