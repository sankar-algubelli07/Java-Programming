package com.javaprojects;

public class ConstructorEmpDetails {

	int empid;
	String empname;
	double sal;
	String empdept;

	//Parameterized Constructor......
	ConstructorEmpDetails(int empid, String empname, double sal, String empdept) {
		this.empid = empid;
		this.empname = empname;
		this.sal = sal;
		this.empdept = empdept;

	}

	void displayEmployeeDetails() {
		System.out.println("******Employee Details********");
		System.out.println("Employee Name is :" + empname);
		System.out.println("Employee ID is :" + empid);
		System.out.println("Employee Salary is :" + sal);
		System.out.println("Employee Department is :" + empdept);
	}

	public static void main(String[] args) {

		ConstructorEmpDetails ce = new ConstructorEmpDetails(18, "sankar", 50000, "software");

		ce.displayEmployeeDetails();

	}

}
