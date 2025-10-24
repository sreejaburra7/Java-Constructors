package com.ThisKeyword;


class Student4{
	void display(Student4 obj) {
		System.out.println("Method called using this keyword");
	}
	void show() {
		display(this);
	}
}


public class Program4 {

	public static void main(String[] args) {
		// 4. Write a program to pass this as a method parameter.
         Student4 s4=new Student4();
         s4.show();
	}

}
