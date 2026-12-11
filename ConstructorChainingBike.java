package com.javaprojects;

public class ConstructorChainingBike {
	String model;
	String brand;
	String color;

	ConstructorChainingBike() {
		this("pulsar");
		System.out.println("No-arg constructor ");
	}

	ConstructorChainingBike(String model) {
		this(model, "NS125");
		System.out.println("one arg constructor");
	}

	ConstructorChainingBike(String model, String brand) {
		this.model = model;
		this.brand = brand;
		this.color = "Black&Grey";

		System.out.println("two arg constructor ");

	}

	public static void main(String[] args) {
		ConstructorChainingBike cb = new ConstructorChainingBike();
		cb.displayBike();

	}

	void displayBike() {
		System.out.println("bike model is :" + model);
		System.out.println("bike brand is :" + brand);
		System.out.println("bike color is :" + color);
	}

}
