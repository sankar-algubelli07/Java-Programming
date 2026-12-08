package com.javaprojects;

public class ConstructorTypes3 {
	int Price;
	String model;
	String brand;

	ConstructorTypes3() {
		System.out.println("No-arg Constructor called");
	};

	ConstructorTypes3(String model, String brand) {
		this.model = model;
		this.brand = brand;
	}

	ConstructorTypes3(int price, String model, String brand) {
		this.Price = price;
		this.model = model;
		this.brand = brand;
	}

	public static void main(String[] args) {
		System.out.println("Main Method startedd");
		ConstructorTypes3 ct = new ConstructorTypes3();
		ct.display();

		ConstructorTypes3 ct1 = new ConstructorTypes3("Samsung", "S24");
		ct1.display();

		ConstructorTypes3 ct2 = new ConstructorTypes3(35000, "Samsung", "S24");
		ct2.display();
	}

	void display() {
		System.out.println("Mobile Price :" + Price);
		System.out.println("Model is :" + model);
		System.out.println("mobile Brand is :" + brand);
	}

}
