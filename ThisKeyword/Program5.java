package com.ThisKeyword;

class Student5{
	Student5 Haii() {
		System.out.println("hii");
		return this;
	}
        Student5 Message() {
		System.out.println("hello how are you");
		return this;
	}
        void show() {
        	System.out.println("good");
        }
}


public class Program5 {

	public static void main(String[] args) {
		// 5. Write a program to return the current class instance using this.
       Student5 s5=new Student5();
       s5.Haii().Message().show();
	}

}
