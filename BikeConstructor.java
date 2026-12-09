package com.javaprojects;

public class BikeConstructor {
	String model;
	String brand;
	String color;
	double price;
	int year;

	// Five-argument constructor
	public BikeConstructor(String model, String brand, String color, double price, int year) {

		this.model = model;
		this.brand = brand;
		this.color = color;
		this.price = price;
		this.year = year;
	}

// Four-argument constructor
	public BikeConstructor(String model, String brand, String color, double price) {

		this(model, brand, color, price, 2026);

	}

//Three argument constructor
	public BikeConstructor(String model, String brand, String color) {
		this(model, brand, color, 140000);

	}

//Two argument constructor
	public BikeConstructor(String model, String brand) {
		this(model, brand, "Black");
		this.model = model;
		this.brand = brand;
	}

//one argument constructor
	public BikeConstructor(String model) {
		this(model, "Pulsar");

	}

	public static void main(String[] args) {

		System.out.println("main method started");
		BikeConstructor b = new BikeConstructor("BS6");
		b.bikeInfo();
		System.out.println("**********************************");
		BikeConstructor b1 = new BikeConstructor("BS6", "Pulsar");
		b1.bikeInfo();
		System.out.println("**********************************");

		BikeConstructor b2 = new BikeConstructor("BS6", "Pulsar", "Black");
		b2.bikeInfo();
		System.out.println("**********************************");

		BikeConstructor b3 = new BikeConstructor("BS6", "Pulsar", "Black", 140000);
		b3.bikeInfo();
		System.out.println("**********************************");

		BikeConstructor b4 = new BikeConstructor("BS6", "Pulsar", "Black", 140000, 2026);
		b4.bikeInfo();
		System.out.println("**********************************");

	}

	void bikeInfo() {
		System.out.println("Bike model is :" + model);
		System.out.println("Bike brand is :" + brand);
		System.out.println("Bike color is :" + color);
		System.out.println("Bike price is :" + price);
		System.out.println("Bike year is :" + year);
	}
}
