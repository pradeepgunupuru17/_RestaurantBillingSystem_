package com.javaintroduction;

public class javaMethods {

	public static void message()
	{
		System.out.println("Hello this is static method");
	}
	public void message2()
	{
		System.out.println("hello this is instance method");
	}
	private static  void method1()
	{
		System.out.println("private method one");
	}
	
	private void method2()	
	{
		System.out.println("private method two");
		message();
	}
	
	protected static void method4()
	{
		System.out.println("protected mehod one");
	}
	protected void method5()
	{
		System.out.println("protected method two");
	}
	
	static void method6()
	{
		System.out.println("default method 1");
	}
	void method7()
	{
		System.out.println("default method 2");
	}
	
	public static int calculate_sum(int a ,int b)
	{
		int sum = a+b;
		return sum;
	}
	void printmessage(String message)
	{
		System.out.println(message);
	}
	void print(String message2)
	{
		System.out.println("awesome");
	}
	public static void main(String[] args) {
		javaMethods obj = new javaMethods();
		message();
		method1();
		obj.method2();
		obj.message2();
		System.out.println(obj.hashCode());
		System.out.println(Math.random());
		System.out.println(Math.PI);
		
		method4();
		obj.method5();
		method6();
		obj.method7();
		
		calculate_sum(90,80);
		obj.printmessage("hello");
		obj.print(" ");
		

	}

}
