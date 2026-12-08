package com.javaprojects;

public class ConstructorTypes2 {
	int Id;
	String name;
	int age;
	String role;
	String country;

	// No-arg Constructor...
	ConstructorTypes2() {
		System.out.println("No-arg Constructor calling");
	}

	ConstructorTypes2(int Id, String name, int age, String role, String country) {
		System.out.println("parameterized constuctor caalling");
		this.Id = Id;
		this.name = name;
		this.age = age;
		this.role = role;
		this.country = country;

	}

	public static void main(String[] args) {
		System.out.println("main method started ");
		ConstructorTypes2 ct = new ConstructorTypes2();
		ct.Id = 18;
		ct.name = "vk";
		ct.age = 37;
		ct.role = "BatsMan";
		ct.country = "INDIA";
		ct.display();
		ConstructorTypes2 ct1 = new ConstructorTypes2(7, "msd", 45, "INDIA", "Batsman");
		ct1.display();

	}

	void display() {
		System.out.println("Player id is :" + Id);
		System.out.println("Player age is :" + age);
		System.out.println("Player name is :" + name);
		System.out.println("Player role is :" + role);
		System.out.println("Player contry is :" + country);

	}
}
