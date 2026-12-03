package com.javaprojects;

public class EmployeeData {

	// static and primitive data...
	static int company_id = 123;
	// static with object...
	static String company_name = "infosys";

	// instance with primitive data...
	int emp_id;
	String emp_name;

	public static void main(String[] args) {

		// local variable and primitive data type..
		double emp_sal = 100000.00;
		// local variable and object data type....
		String emp_role = "Associate Software tainee";

		// Accessing static data directly or by using class or using object reference
		// variable...
		// note: But the recommended approach is to access the static variable by using
		// class name...

		// static data to access by using directly
		System.out.println("Company Name :" + company_name);
		System.out.println("Company Id :" + company_id);

		// another way to access the static data by using class..
		System.out.println("Company Name :" + EmployeeData.company_name);
		System.out.println("Company Id :" + EmployeeData.company_id);

		// another way to access the static data by using object reference variable....
		EmployeeData e1 = new EmployeeData();
		System.out.println("Company Name :" + e1.company_name);
		System.out.println("Company Id :" + e1.company_id);

		System.out.println("*********Static data can't access by using object reference variable***********");
		EmployeeData e2 = null;
		System.out.println("Company Name :" + e2.company_name);
		System.out.println("Company Id :" + e2.company_id);

		System.out.println("***************************************");
		// Accessing instance data by using object reference variable....
		e1.emp_name = "sankar";
		e1.emp_id = 1807;
		System.out.println("Company Name :" + e1.company_name);
		System.out.println("Company Id :" + e1.company_id);

	}

}
