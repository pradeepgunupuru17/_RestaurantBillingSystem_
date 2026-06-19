package com.javaintroduction;

public class Employee {
     static int number = 50;
	   int empid;
	   String ename;
	   int salary;
	   String Dept;
	   
	public static void main(String[] args) {
		int number = 45;
		int empid = 60;
		Employee obj = new 	Employee();
		 obj.empid = 1;
		 obj.ename = "pradeep";
		 obj.salary = 50000;
		 obj.Dept = "HealthCare";
		 System.out.println("Empid : "+obj.empid);
		 System.out.println("ename :"+obj.ename);
         System.out.println("salary : "+obj.salary);
         System.out.println("Dept : "+obj.Dept);
         System.out.println();
         Employee obj1 = new Employee();
		 obj1.empid = 2;
		 obj1.ename = "madhu";
		 obj1.salary = 60000;
		 obj1.Dept = "Financial";
		 System.out.println("Empid : "+obj1.empid);
		 System.out.println("ename :"+obj1.ename);
         System.out.println("salary : "+obj1.salary);
         System.out.println("Dept : "+obj1.Dept);
         System.out.println();
         Employee obj2 = new Employee();
		 obj2.empid = 3;
		 obj2.ename = "lokesh";
		 obj2.salary = 65000;
		 obj2.Dept = "business";
		 System.out.println("Empid : "+obj2.empid);
		 System.out.println("ename :"+obj2.ename);
         System.out.println("salary : "+obj2.salary);
         System.out.println("Dept : "+obj2.Dept);
         
         
         
         System.out.println(number);
         System.out.println(Employee.number);
         System.out.println(empid);
         System.out.println(obj.number);
	}

}
