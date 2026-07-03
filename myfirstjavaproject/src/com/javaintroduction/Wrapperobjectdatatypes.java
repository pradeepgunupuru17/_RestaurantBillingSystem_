package com.javaintroduction;

public class Wrapperobjectdatatypes {
	Byte b1 = 127;
	Short s1 =3000;
	Integer i1 =123456;
	Float f1 =12345.621F;
	Double d1 = 12346.25;
	Character c1 = 'A';
	Boolean B1 = true;
	
	
	// converting primitive datatypes into wrapper object datatypes is called Auto boxing. in this also we can write directly
	Integer i2 = i1;
	Character c2 = c1;
	
	// converting object data types into primitive data types is called Auto unboxing. we can write directly
	
	int i3 = i2;
	char c3 = c2;
	
	// Wrapper Caching
	Integer i4 = 120;
	Integer i5 = 120;
	Integer i6 = 135;
	Integer i7 = 135;
	
    
	public static void main(String[] args) {
		Wrapperobjectdatatypes obj = new Wrapperobjectdatatypes();
		System.out.println(obj.b1);
		System.out.println(obj.s1);
		System.out.println(obj.i1);
		System.out.println(obj.f1);
		System.out.println(obj.d1);
		System.out.println(obj.c1);
		System.out.println(obj.B1);
		
		System.out.println("---------------------------------------------");
		System.out.println(obj.i2);
		System.out.println(obj.c2);
		System.out.println("---------------------------------------------");
		System.out.println(obj.i3);
		System.out.println(obj.c3);
		System.out.println("---------------------------------------------");
		
		System.out.println("wrapper caching");
		System.out.println(obj.i4 == obj.i5); // == operator checks addresses are equal or not
		System.out.println(obj.i4.equals (obj.i5));
		System.out.println(obj.i6 == obj.i7);
		System.out.println(obj.i6 .equals (obj.i7)); // .equals checks values are equal or not
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
