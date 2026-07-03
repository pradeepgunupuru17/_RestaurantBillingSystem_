package com.javaintroduction;

public class Chocolate {
	public static void main(String[] args) {
	       
     float chococost = 18.5f;
     int Totalcost = 360;
     double purchased_choco = (Totalcost/chococost);
     double freechoco = purchased_choco/5;
     double Total_choco = freechoco + purchased_choco;
     
     System.out.println("chocolates purchased is : "+purchased_choco);
     System.out.println("free chocolates provided are :"+freechoco);
     System.out.printf("Total number of chocolates received are :"+Total_choco);
	}

}
