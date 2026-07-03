package com.javaintroduction;

public class TestDemo {
	Integer empno = 55;
    String ename = "pradeep";
    Double salary = 5000d;
    String hiredate = "03/07/2026";
    Integer experience = 1;
    Double Ansal = salary * 12;
    Double Bonus = 10 % (Ansal);
    {
    System.out.println("empno is :"+empno);
    System.out.println("ename is :"+ename);
    System.out.println("salary is :"+salary);
    System.out.println("hiredate is :"+hiredate);
    System.out.println("experience is :"+experience);
   System.out.println("Annual Salary is : "+Ansal);
   System.out.println("Annual bonus is :"+Bonus);
   System.out.println("Total earnings :"+(Ansal+Bonus));
   
    }  
	public static void main(String[] args) {
		TestDemo obj = new TestDemo();
	}

}
