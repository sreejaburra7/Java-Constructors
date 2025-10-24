package com.ThisKeyword;

class student1{
	int id;
	String name;
	
	student1(){
		this(101,"sreeja");
		System.out.println("default constructor");
	}

	public student1(int id, String name) {
		this.id=id;
		this.name=name;
	}
	void display() {
		System.out.println("Id: "+id+",Name: "+name);
	}
	
}
public class Program2 {

	public static void main(String[] args) {
		// 2. Write a program where this is used to call another constructor in the same class.
       student1 s1=new student1();
       s1.display();

	}

}
