package com.javaprojects;

//public class TestProject15 {
//    void sankar() {
//    System.out.println("************");
//    }
//    //out of scope or method inside 
//    static {
//    	System.out.println("welcome to java");
//    	TestProject15 s2 = new TestProject15();
//    	System.out.println("java is simple");
//    	
//    	
//    }
//
//	@Override
//	protected void finalize() throws Throwable {
//		System.out.println("finalize method called");
//	
//
//	}
//	
//      //main method 
//	public static void main(String[] args) {
//		
//          // objects created
//		TestProject15 t1 = new TestProject15();// 1dbd16a6
//		TestProject15 t2 = new TestProject15();// 7ad041f3
//		TestProject15 t3 = new TestProject15();// 251a69d7
//
//		System.out.println(t1);
//		System.out.println(t2);
//		System.out.println(t3);
//
//		// nullifying the object
//		 t1=null;
//	    System.out.println(t1);
//
//		// re-assigning the object
//		t3 = t2;
//		System.out.println(t2);
//		
//		//Anonymous Object in Java
//		 new TestProject15().sankar();
//garbage collector...
//		System.gc();
//
//	}
//
//}  

//	public class TestProject15 {
//		@Override
//		protected void finalize() throws Throwable {
//			System.out.println("finalize method calling");
//		}
//
//		void sas() {
//			System.out.println("@@@@@@@@@");
//
//		}
//
//		static {
//			System.out.println("$$$$$$$$$$");
//			TestProject15 ss = new TestProject15();
//			System.out.println("&&&&&&&&&");
//		}
//
//		public static void main(String[] args) {
//
//			TestProject15 s = new TestProject15();// 1dbd16a6
//			TestProject15 c = new TestProject15();// 7ad041f3
//			TestProject15 sa = new TestProject15();// 251a69d7
//			TestProject15 r = new TestProject15();// 7344699f
//			TestProject15 ad = new TestProject15();// 6b95977
//			System.out.println(s);
//			System.out.println(c);
//			System.out.println(sa);
//			System.out.println(r);
//			System.out.println(ad);
//
//			// nullifying the objects
//			s = null;
//			System.out.println(s);
//
//			// re-assigning the objects
//			c = sa;
//			System.out.println(sa);
//
//			// Anonymous Object in Java
//			new TestProject15().sas();
//            //garbage collector...
//			System.gc();
//
//		}
//	}
//	
///
//public class TestProject15 {
//	@Override
//	protected void finalize() throws Throwable {
//		System.out.println("final method calling...");
//	}
//
//	void sai() {
//		System.out.println("sai mmethod called");
//
//	}
//
//	// out of scope.....or.....method inside of the object.......
//	static {
//		System.out.println("ssssssssssss");
//		TestProject15 s5 = new TestProject15();
//		System.out.println("aaaaaaaaaaaaa");
//	}
//
//	// main method.....
//	public static void main(String[] args) {
//		TestProject15 s1 = new TestProject15();// 1dbd16a6
//		TestProject15 s2 = new TestProject15();// 7ad041f3
//		TestProject15 s3 = new TestProject15();// 251a69d7
//		System.out.println(s1);
//		System.out.println(s2);
//		System.out.println(s3);
//		// nullifying the object.....
//		s1 = null;
//		System.out.println(s1);
//
//		// re-assigning the object....
//		s2 = s3;
//		System.out.println(s2);
//		System.out.println(s3);
//		// anonymous of the object....
//		new TestProject15().sai();
//		// garbage collector...
//		System.gc();
//
//	}
//}

public class TestProject15 {
	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize method");
	}

	public static void main(String[] args) {
		TestProject15 a = new TestProject15();
		TestProject15 b = new TestProject15();
		TestProject15 c = new TestProject15();

		a = b;
		b = c;
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.gc();

	}
}
