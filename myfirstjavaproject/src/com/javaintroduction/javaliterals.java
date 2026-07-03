package com.javaintroduction;

public class javaliterals {

	public static void main(String[] args) {
		// 1. Integer Literals
		
		// i).Decimal literals
		int a = 50;
		float b = 5.6f;
		
		// ii) octal literals
		int c = 0512;
		float d = 07.12f;
		
		
		// iii) Hexa decimal literals
		double e = 0x123;
		float f = 0x45f;
		
		// iv) Binary literals
		int g = 0b101;
		float h = 0b011;
		
		
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
		System.out.println(e);
		System.out.println(f);
		System.out.println(g);
		System.out.println(h);
		System.out.println("--------------------------------------------------");
		
		
		// 2.floating literals
		
		float f1 = 102f;
		System.out.println(f1);
		
		float f2 = 104.54f;
		System.out.println(f2);
		
		float f3 = 0x12f;
		System.out.println(f3);
		
		float f4 = 0x345f;
		System.out.println(f4);
		
		// float f5 = 0x234.56f;
		// this cannot work because syntax is invalid in hexadecimal format to execute we should write like this  float f5 = 0x234.56p0f; // Valid syntax

		float f5 = 0125;
		System.out.println(f5);
		// it is valid because  octal can converts into int and also int can store float values like 86.0
		
		// float f6 = 0125.76
		// it is invalid because octal are not supported in  floating literals only decimal and hexa decimal literals  will work . under octal also  numbers like 01234 will work there
		
		float f7 = 125;
		System.out.println(f7);
		
		float f8 = 0134F;
		System.out.println(f8);
		
		
		
		
		// 3. char literals
		
		char c1 = 'A';
		char c2 = 'B';
		char c3 = 0456;
		char c4 = 0x234;
		char c5 = '\u0034';
		char c6 = '\n';
		System.out.println(c1);
		System.out.println(c2);
		System.out.println(c3);
		System.out.println(c4);
		System.out.println(c5);
		System.out.println(c6);
		
		
		// 4. boolean literals
		 boolean hello = true;
		 boolean hii = false;
		 System.out.println(hello);
		 System.out.println(hii);
		 
		 
		 // 5.string literals
		  String s = "pradeep";
		  String s1 = null;
		  System.out.println(s);
		  System.out.println(s1);
		  System.out.println(s.length());
		//   System.out.println(s1.length()); this is null pointer exception because null does not contain any string so it gives npe
				
		
		
	}

}
