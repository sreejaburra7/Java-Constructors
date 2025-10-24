package com.ThisKeyword;

class Student{
	int id;
	String name;
	
	Student(int id,String name){
		this.id=id;
		this.name=name;
	}
	void display() {
		System.out.println("Id: "+id+",Name: "+name);
	}
}

public class Program1 {

	public static void main(String[] args) {
		// 1. Write a program to show how this refers to the current object
         
		Student s1=new Student(101,"sreeja");
		s1.display();
	}

}
