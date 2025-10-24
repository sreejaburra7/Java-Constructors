package com.constructor;

class Student2{
	int id;
	String name;
	
	Student2(int id,String name){
		this.id=id;
		this.name=name;
	}
	void display() {
        System.out.println("ID: "+id+", Name: "+name);
    }
}

public class Problem2 {

	public static void main(String[] args) {
		//2. Write a program to create a class with a parameterized constructor and initialize values
   Student2 s2=new Student2(19, "Nandhu");
   s2.display();
	}

}
