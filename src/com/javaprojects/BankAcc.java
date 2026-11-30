package com.javaprojects;

//public class BankAcc {

//	static int count = 100;
//// account holder details.... //account number automatically increased
/// using count++
//	int accountnumber = count++;
//	String holdername = "sankar";
//	long mobileno = 837461625L;
//	String ifsc = "SBI0064343";
//	float balance = 9500.9f;
//
//	String name = "shivakumar";
//	long phnno = 837461625L;
//	String sifsc = "SBI006455";
//	float Accbalance = 95000f;
//
//	public static void main(String[] args) {
//		BankAcc b = new BankAcc();
//		System.out.println(b.accountnumber);
//		System.out.println(b.holdername);
//		System.out.println(b.mobileno);
//		System.out.println(b.ifsc);
//		System.out.println(b.balance);
//		System.out.println("-------------------");
//		System.out.println(count);
//		System.out.println(b.name);
//		System.out.println(b.phnno);
//		System.out.println(b.sifsc);
//		System.out.println(b.Accbalance);

// System.out.println("count:"+count);

//		System.out.println("accountnumber" + b.accountnumber + "\n" + "name:" + b.name + " \n" + "ifsc:" + b.ifsc
//				+ " \n" + "phnno:" + b.phnno + "\n" + "balance :" + b.balance);
//	}
//}

public class BankAcc {
	static int count = 120;
	int acccountnumber = count++;
	String holdername = "sankar";
	long mobile = 7569069973L;
	String IFSCcode = "SBI0001234";
	float balance = 8000.00F;

	int sacccountnumber = count++;
	String sholdername = "sai";
	long smobile = 7569069973L;
	String sIFSCcode = "SBI0001234";
	float sbalance = 8000.00F;

	public static void main(String[] args) {
		BankAcc a1 = new BankAcc();

		System.out.println(a1.acccountnumber);
		System.out.println(a1.holdername);
		System.out.println(a1.mobile);
		System.out.println(a1.IFSCcode);
		System.out.println(a1.balance);

		System.out.println(a1.sacccountnumber);
		System.out.println(a1.sholdername);
		System.out.println(a1.mobile);
		System.out.println(a1.sIFSCcode);
		System.out.println(a1.sbalance);

	}

	{
		count++;
	}
}