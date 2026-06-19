package com.javaintroduction;

public class Test {
	public static void main(String[] args) {
	   System.out.println("main method executed");
	   method1();
	}
	
	
	static  void method1()
	{
		System.out.println("static method 1 executed");
		
		method2();
	}
	static void method2()
	{
		System.out.println("static method 2 executed");
		Test obj = new Test();
		obj.method11();
	}
	
	
	
	void method11()
	{
		System.out.println("instance method 1 executed");
	    method22();
	}
	void method22()
	{
		System.out.println("instance method 2 executed");	  

	}
}
