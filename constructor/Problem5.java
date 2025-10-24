package com.constructor;

class Student5{
	int id;
	String name;
	
	Student5(){
		this(100,"sreeja");
		System.out.println("Default constructor");
	}

	 Student5(int i, String n) {
		id=i;
		name=n;
		System.out.println("another constructor called");
	}
}
public class Problem5 {

	public static void main(String[] args) {
		//5. Write a program to call a constructor from another constructor using this().
      Student5 s5=new Student5();
      

	}

}
