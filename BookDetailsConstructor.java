package com.javaprojects;
//Create a Book class with instance variables title (String) and price (double). 

//Write a parameterized constructor where the parameter names are identical to the instance variable names,
//and write a display() method to print the book details.

public class BookDetailsConstructor {
	String bookTitel;
	double price;
	int quantity;
	String author;
	double totalPrice;
	double finalPrice;

	BookDetailsConstructor(String bookTitle, double price) {
		System.out.println("Parameterized constructor");
		this.bookTitel = bookTitle;
		this.price = price;
	}

	BookDetailsConstructor(String bookTitle, double price, int quantity) {
		System.out.println("Parameterized constructor");
		this.bookTitel = bookTitle;
		this.price = price;
		this.quantity = quantity;
	}

	BookDetailsConstructor(String bookTitle, double price, int quantity, String author) {
		System.out.println("Parameterized constructor");
		this.bookTitel = bookTitle;
		this.price = price;
		this.quantity = quantity;
		this.author = author;
	}

	public static void main(String[] args) {
		BookDetailsConstructor bc = new BookDetailsConstructor("Moral Stories", 200);
		bc.displaybookDetaild();
		BookDetailsConstructor bc1 = new BookDetailsConstructor("How To Reach your Goal", 250, 4);
		// bc1.totalPrice();
		bc1.displaybookDetaild();
		bc1.totalPrice();
		BookDetailsConstructor bc2 = new BookDetailsConstructor("How To Became A Rich Person", 300, 4, "sankar");
		bc2.totalPrice();
		bc2.displaybookDetaild();
		bc2.finalPrice();

	}

	void displaybookDetaild() {
		System.out.println(" book title is :" + bookTitel);
		System.out.println("book price is :" + price);
		System.out.println("quantity of book :" + price);
		System.out.println("book author is : " + author);
	}

	void totalPrice() {
		totalPrice = quantity * price;
		System.out.println("Total Price of book :" + totalPrice);
	}

	void finalPrice() {
		finalPrice = totalPrice + totalPrice;
		System.out.println("final bill of books:" + finalPrice);
	}
}
