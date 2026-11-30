package com.javaprojects;

//class TestProject14 {
//	
//	{
//		
//		System.out.println("instance block executed");
//	}
//	static {
//		System.out.println("static block executed");
//	}
//
//	TestProject14 () {
//		System.out.println("Constructor Executed");
//	}
//
//	void main(String[] args) {
//
//		System.out.println("main method executed");
//
//	}
//
//}
class TestProject14 {

	// Instance block
	{
		System.out.println("Instance block executed");
	}

	// Static method
	static void demo() {
		System.out.println("Static method executed");
	}

	// instance methid
	void vijju() {
		System.out.println("Instance method executed");
	}

	// Java 25 instance main method
	void main() {
		// TestProject14 t = new TestProject14();
		demo();
		vijju();
		System.out.println("Main method executed");
	}
}

//class TestProject14 {
//	{
//		System.out.println("instance B1");
//	}
//	{
//		System.out.println("instance B2");
//	}
//	void main() {
//		
//	}
//	static {
//		TestProject14 T1 = new 
//		System.out.println("static B1");
//	}
//	static {
//		System.out.println("static B2");
//	}
//	
//	
//}