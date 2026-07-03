package com.javaintroduction;

public class BankManagement {
    static int acno = 1000;
     String customername;
	 int acbalance;
	 
	 {
		 acno++;
	 }

	public static void main(String[] args) {
		
		BankManagement a1 = new BankManagement();
		a1.customername = "pradeep";
		a1.acbalance = 50000;
		System.out.println("Account Number : "+acno);
		System.out.println("Customer Name : "+a1.customername);
		System.out.println("acbalance : "+a1.acbalance);
		
		BankManagement a2 = new BankManagement();
		a2.customername = "jitendra";
		a2.acbalance = 60000;
		System.out.println("Account Number : "+acno);
		System.out.println("Customer Name : "+a2.customername);
		System.out.println("acbalance : "+a2.acbalance);
		
		
		
		BankManagement a3=new BankManagement();
		a3.customername ="kumar";
		a3.acbalance = 70000;
		System.out.println("Account Number : "+acno);
		System.out.println("Customer Name : "+a3.customername);
		System.out.println("acbalance : "+a3.acbalance);
		
	

	}

}
