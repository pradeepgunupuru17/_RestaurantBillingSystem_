package com.javaintroduction;

public class Methodoverloading {

	
	public int  add(int a,int b)
	{
	     return a+b;
	}
	public double add(double a , double b)
	{
		return a+b;
	}
	public double add(double a, int b)
	{
		return a+b;
	}
	public static double add(int a,double b)
	{
		return a+b;
	}
	public int multiply(int a , int b)
	{
		return a * b;
	}
	public static void main(String[] args) {
		
		Methodoverloading obj = new Methodoverloading();
		System.out.println(obj.add(256,98.75));
		System.out.println(obj.multiply(12,13));
		
	}

}
