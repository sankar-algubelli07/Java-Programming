package com.javaprojects;

public class Employee {
	static int eid = 10;
	static int count = 10;
	{
		count++;
	}
	String ename;
	long mobilenum;
	String deptname;
	// float sal;
	double sal;
	double totalsal;
	int age;
	boolean active;
	char gender;
	// float bonus;
	double bonus;

	static void sankar() {
		Employee e = new Employee();

		e.ename = "sai";
		e.mobilenum = 7569069972L;
		e.deptname = "IT";
		e.sal = 40500.00F;
		e.totalsal = 39000.50;
		e.age = 23;
		e.active = true;
		e.gender = 'M';
		e.bonus = 1000.50F;
		e.siva();

		Employee e1 = new Employee();
		e1.ename = "sam";
		e1.mobilenum = 7569069972L;
		e1.deptname = "IT";
		e1.sal = 40500.00F;
		e1.totalsal = 39000.50;
		e1.age = 23;
		e1.active = true;
		e1.gender = 'M';
		e1.bonus = 1000.50F;
		e1.siva();

		Employee e2 = new Employee();
		e2.ename = "sandy";
		e2.mobilenum = 7569069972L;
		e2.deptname = "IT";
		e2.sal = 40500.00F;
		e2.totalsal = 39000.50;
		e2.age = 23;
		e2.active = true;
		e2.gender = 'M';
		e2.bonus = 1000.50F;
		e2.siva();
	}

	void siva() {
		System.out.println(count);
		System.out.println(ename);
		System.out.println(mobilenum);
		System.out.println(deptname);
		System.out.println(sal);
		System.out.println(totalsal);
		System.out.println(age);
		System.out.println(active);
		System.out.println(gender);
		System.out.println(bonus);
		System.out.println("total:" + add());

	}

	double add() {
		return (sal + bonus);
	}

	// float add() {
	// return (sal+bonus);
	// }

	public static void main(String[] args) {
		sankar();

	}

}
