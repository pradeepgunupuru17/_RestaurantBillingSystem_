package com.javaintroduction;

public class Staticandinstancemethods {

	
	public static void method1()
	{
		System.out.println("static method 1 executed");
		method2();
	}
	public static void method2()
	{
		System.out.println("static method 2 executed");
		method3();
	}
	public static void method3()
	{
		System.out.println("static method 3 executed");
	     Staticandinstancemethods obj = new Staticandinstancemethods();
         obj.instancemethod1();
	}
	
	
	void instancemethod1()
	{
		System.out.println("instance method 1 executed");
	    instancemethod2();

	}
	void instancemethod2()
	{
		System.out.println("instance method 2 executed");
		instancemethod3();
	}
	void instancemethod3()
	{
		System.out.println("instance method 3 executed");
	}
	
	public static void main(String[] args) {
     System.out.println("main method executed");
     method1();
     
	}

}
