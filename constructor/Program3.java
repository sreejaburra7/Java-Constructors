package com.constructor;

class Student3{
	int id;
	String name;
	
	Student3(){
		System.out.println("default");
	}
	Student3(int i,String n){
		this.id=i;
		this.name=n;
		System.out.println("parameterized constructor");
	}
}

public class Program3 {

	public static void main(String[] args) {
		// 3. Write a program to create multiple constructors (constructor overloading).
      Student3 s3=new Student3();
      Student3 s2=new Student3(11,"nandhu");
	}

}
