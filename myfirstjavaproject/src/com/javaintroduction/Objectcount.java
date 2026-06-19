package com.javaintroduction;

public class Objectcount {
	
	 static
	
	{
		
	    System.out.println("static block executed");
	}
	 
	 {
		 System.out.println("Instance method created");
	 }
	public static void main(String[] args) {
		
		Objectcount a2 = new Objectcount();
		System.out.println("main method executed");
		// System.out.println(a1);

	}

}
