package com.javaprojects;

//Constructor Chaining .......
public class ConstructorChainingMobile {
	String brand;
	String model;
	String color;
	double price;

	public ConstructorChainingMobile() {

		System.out.println("No-arg constructor");
		this("Samsung");
	}

	ConstructorChainingMobile(String brand) {

		System.out.println("one arg constructor");
		this(brand, "s24");
	}

	ConstructorChainingMobile(String brand, String model) {
		System.out.println("Two arg constructor ");
		this(brand, model, "black");

	}

	ConstructorChainingMobile(String brand, String model, String color) {

		this.brand = brand;
		this.model = model;
		this.color = color;
		this.price = 35000.00;

		System.out.println("three arg constructor");
	}

	public static void main(String[] args) {
		ConstructorChainingMobile cm = new ConstructorChainingMobile();

		cm.displayMobile();
	}

	void displayMobile() {
		System.out.println("mobile brand is :" + brand);
		System.out.println("mobile model is :" + model);
		System.out.println("mobile color is :" + color);
		System.out.println("mobile price is :" + price);

	}
}
