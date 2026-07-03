package com.javaintroduction;
import java.math.BigInteger;
import java.math.BigDecimal;

public class Objectdatatypes {

	public static void main(String[] args) {
		String s = "pradeep";
		StringBuilder s1 = new StringBuilder("kumar");
		StringBuffer s2 = new StringBuffer("Gunupuru");
		BigDecimal b1 = new BigDecimal("12345678");
		BigDecimal b2 = new BigDecimal("12345.621345");
		BigInteger b3 = new BigInteger("12345678");
		BigInteger b4 = new BigInteger("12345678");
		System.out.println(s);
		System.out.println(s1);
		System.out.println(s2);
		System.out.println(b1);
		System.out.println(b2);
		System.out.println(b2.add(b1));
		System.out.println(b3.multiply(b4));
		System.out.println(b3.subtract(b4));
		System.out.println(b3.divide(b4));
		
		
		
		
	

	}

}
