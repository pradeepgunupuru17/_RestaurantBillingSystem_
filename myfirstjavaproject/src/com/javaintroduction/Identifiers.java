package com.javaintroduction;

public class Identifiers {

	public static void main(String[] args) {
		String studentname = "pradeep";
		int age = 22;
		int salary = 5000;
		int rollnumber = 55;
		byte b = 127;
		b++;
		char ch = 'A';
		ch++;
		System.out.println(studentname);
		System.out.println(age);
		System.out.println(salary);
		System.out.println(rollnumber);
		System.out.println(b);
		System.out.println((double)ch);
System.out.println("---------------------------------------------------------------------------------------------------------------");
		
		int a = 50;
		// Implicit Type Casting
		double c = a;
		System.out.println(a);
		float f = a;
		System.out.println(a);
		// Explicit Type Casting
		byte bb= (byte)a;
		System.out.println(bb);
		char chh = 'B';
		System.out.println((int)chh);
		char chhh = 99;
		System.out.println(chhh);
		float ff = 111111f;
		System.out.println(ff);
		short  sh = 1234;
		System.out.println((float)sh);
		char ch1 = 'Z';
		System.out.println ((int)ch1) ;

	}

}
