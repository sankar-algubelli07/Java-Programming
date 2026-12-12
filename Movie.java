package com.javaprojects;

public class Movie {
	String director;
	String hero;
	String heroine;
	double budget;
	String name;

	Movie() {

	}

	Movie(String director, String hero, String heroine, double budget, String name) {
		super();
		this.director = director;
		this.hero = hero;
		this.heroine = heroine;
		this.budget = budget;
		this.name = name;

	}

	Movie(Movie m) {
		this.director = m.director;
		this.hero = m.hero;
		this.heroine = m.heroine;
		this.budget = m.budget;
		this.name = m.name;
	}

	public static void main(String[] args) {

		Movie m = new Movie();
		m.movieDetails();

		Movie m1 = new Movie("Rajamouli", "Mahesh babu", "Priyanka Chopra", 500000000.00, "Varanasi");
		m1.movieDetails();

		Movie m2 = new Movie(m1);
		m2.movieDetails();

	}

	void movieDetails() {
		System.out.println("movie Director :" + director);
		System.out.println("movie hero :" + hero);
		System.out.println("movie heroine :" + heroine);
		System.out.println("movie budget :" + budget);
		System.out.println("movie name :" + name);
	}
}
