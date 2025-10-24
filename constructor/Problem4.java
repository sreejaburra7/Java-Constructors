package com.constructor;

class Student4{
	int id;
	String name;
	
	Student4(int i,String n){
		id=i;
		name=n;
	}
	
	Student4(Student4 s){
		id=s.id;
		name=s.name;
		System.out.println("copy constructor values"+id +"  "+name);
	}
	void display() {
		System.out.println("id:"+id+",Name:"+name);
	}
}

public class Problem4 {

	public static void main(String[] args) {
		//4. Write a program to copy values from one object to another using a copy constructor.
		Student4 s1 = new Student4(101, "Sreeja");
        Student4 s2 = new Student4(s1);
        s2.display();
	}

}
