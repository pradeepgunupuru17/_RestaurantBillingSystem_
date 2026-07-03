package com.javaintroduction; 
class A1{
	int var1;
}
class B1{ 
	int var2;
	A1 a;
}

public class GGG {
public static void main(String[] args) {
	B1 b=new B1();
	System.out.println(b.a.var1);
}
}
