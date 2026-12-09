
package com.javaprojects;

public class ConstructorEmployeeDetails1 {

    String empname;
    double sal;
    String Companyname;
    String empdept;
    int deptno;

    // No-argument constructor
    ConstructorEmployeeDetails1() {
        System.out.println("No-arg constructor called");
    }

    // One-argument constructor
    public ConstructorEmployeeDetails1(String empname) {
        System.out.println("One-arg constructor");
        this.empname = empname;
    }

    // Two-argument constructor
    public ConstructorEmployeeDetails1(String empname, double sal) {
        System.out.println("Two-arg constructor");
        this.empname = empname;
        this.sal = sal;
    }

    // Three-argument constructor
    public ConstructorEmployeeDetails1(String empname, double sal,
                                        String companyname) {
        System.out.println("Three-arg constructor");
        this.empname = empname;
        this.sal = sal;
        this.Companyname = companyname;
    }

    // Four-argument constructor
    public ConstructorEmployeeDetails1(String empname, double sal,
                                        String companyname, int deptno) {
        System.out.println("Four-arg constructor");
        this.empname = empname;
        this.sal = sal;
        this.Companyname = companyname;
        this.deptno = deptno;
    }

    // Five-argument constructor
    public ConstructorEmployeeDetails1(String empname, double sal,String companyname, String empdept,int deptno) {
        System.out.println("Five-arg constructor");
        this.empname = empname;
        this.sal = sal;
        this.Companyname = companyname;
        this.empdept = empdept;
        this.deptno = deptno;
    }

    void display() {
        System.out.println("Employee name: " + empname);
        System.out.println("Employee salary: " + sal);
        System.out.println("Employee company: " + Companyname);
        System.out.println("Employee department: " + empdept);
        System.out.println("Employee department number: " + deptno);
        System.out.println("---------------------------");
    }

    public static void main(String[] args) {

        ConstructorEmployeeDetails1 c =
            new ConstructorEmployeeDetails1();
        c.display();

        ConstructorEmployeeDetails1 c1 =
            new ConstructorEmployeeDetails1("Sankar");
        c1.display();

        ConstructorEmployeeDetails1 c2 =
            new ConstructorEmployeeDetails1("Sankar", 100000.00);
        c2.display();

        ConstructorEmployeeDetails1 c3 =
            new ConstructorEmployeeDetails1("Sankar", 100000.00, "Infosys");
        c3.display();

        ConstructorEmployeeDetails1 c4 =
            new ConstructorEmployeeDetails1("Sankar", 100000.0,"Infosys", 10);
        c4.display();

        ConstructorEmployeeDetails1 c5 =
            new ConstructorEmployeeDetails1("Sankar", 100000.00,"Infosys", "IT", 10);
        c5.display();
    }
}
