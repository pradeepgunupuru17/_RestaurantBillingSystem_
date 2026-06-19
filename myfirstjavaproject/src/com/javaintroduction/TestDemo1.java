package com.javaintroduction;
import java.sql.*;
public class TestDemo1 {

	public static void main(String[] args) throws ClassNotFoundException {
	  System.out.println("Main method Started");
	  System.out.println("Good Morning");
	  Class.forName("java.lang.System");
	  System.out.println(System.class.getClassLoader());
	  Class.forName("java.lang.Class");
	  System.out.println(Class.class.getClassLoader());
	  Class.forName("com.javaintroduction.TestDemo1");
	  System.out.println(TestDemo1.class.getClassLoader());
	  Class.forName("java.sql.Driver");
	  System.out.println(Driver.class.getClassLoader());
	 

	  
	}

}
