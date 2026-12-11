package com.javaprojects;

public class Car {
// Declare three instance variables......
	String brand;
	String model;
	int year;

	Car(String brand, String model, int year) {
//initialize all three variables.....
		this.brand = brand;
		this.model = model;
		this.year = year;
	}

	Car(String brand, String model) {

		// call the 3-parameter constructor using this() and pass 2026
		this(brand, model, 2026);
	}

	// display all car details.....
	void displayDetails() {
		System.out.println("Brand: " + brand);
		System.out.println("Model: " + model);
		System.out.println("Year: " + year);
	}

	public static void main(String[] args) {
		// object using the 2-parameter constructor.....
		Car c = new Car("Toyata", "Fortuner");
		// Call the display Method.....
		c.displayDetails();
	}

}
