package com.ThisKeyword;

class student2{
	int age;
	
	void ageMethod(int age) {
		this.age=age;
	}
	void show() {
		System.out.println("Age: "+age);
	}
}


public class Program3 {

	public static void main(String[] args) {
		// 3. Write a program to differentiate between local variables and instance variables using this
      student2 s=new student2();
      s.ageMethod(20);
      s.show();
      
		
		
	}

}
