package com.javaintroduction;

public class Garbage {
	@Override
	protected void finalize() throws Throwable {
		// TODO Auto-generated method stub
		System.out.println("finalize called");
	}
	
	
	void pradeep()
	{
		
		// 3. object inside a method or out of scope.
		Garbage g1 = new Garbage();
		System.out.println(" method inside a class");
		System.out.println(g1);
	}
    
	public static void main(String [] args)
	{
		System.out.println("main method started");
	Garbage g1 = new Garbage();
	Garbage g2 = new Garbage();
	Garbage g3 = new Garbage();
	
	
	// System.out.println(g1); // 2b2fa4f7
	// System.out.println(g2);  // 1dbd16a6
	// System.out.println(g3);  // 7ad041f3
	
	
	g1 = null; // 1. Nullifying the reference.
	
	
	//2. Reassigning the reference. 
	Garbage g4 = new Garbage();
	g4 = g2;
	
	//3. out of scope or object inside a method.
	g4.pradeep();
	
	
	// 4. Anonymous object
	
	new Garbage().pradeep();
	
	
	
	
	
	
	
	
    System.gc();
    
    
	System.out.println(g1);
	System.out.println(g2);
	System.out.println(g3);
	System.out.println(g4);
	
	
	
	
	
	
	
	System.out.println("main method ended");
	
	}

}
