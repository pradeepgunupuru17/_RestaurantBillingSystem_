package com.javaintroduction;

public class Test1 {

	int a = 20;
	float b = 5.6f;
	double c = 993.345;
	long d = 20;
	 public void addition()
	 {
		 
		 double sum = a+b+c;
		 System.out.println("int value :"+a);
		 System.out.println("float value :"+b);
		 System.out.println("double value :"+c);
		 System.out.println("long value :"+d);
		 System.out.println("Total sum is :"+sum);
	 }
	   
	public static void main(String[] args) {
	    Test1 obj = new Test1();
	    obj.addition();

	}

}
