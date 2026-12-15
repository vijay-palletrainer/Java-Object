package com.college.objects;

public class College {

	public static void main(String[] args) {
		//creating multiple student objects using single student class
		Student st1 = new Student();
		System.out.println("Student1 name = " + st1.name);
		System.out.println("Student1 age = " + st1.age);
		System.out.println("Student1 marks = " + st1.marks);
		System.out.println("Student1 Status = " + st1.isGood);
		
		System.out.println("________________________________________");
		//changing default values in student1 object
		st1.name = "Kiran";
		st1.age = 20;
		st1.marks = 90;
		st1.isGood = true;
		System.out.println("After update Student1 name = " + st1.name);
		System.out.println("After update Student1 age = " + st1.age);
		System.out.println("After update Student1 marks = " + st1.marks);
		System.out.println("After update Student1 Status = " + st1.isGood);
		System.out.println("________________________________________");
		
		
		//student 2
		Student st2 = new Student();
		st2.name = "Varun";
		st2.age = 21;
		st2.marks = 40;
		st2.isGood = false;
		
		System.out.println("After update Student2 name = " + st2.name);
		System.out.println("After update Student2 age = " + st2.age);
		System.out.println("After update Student2 marks = " + st2.marks);
		System.out.println("After update Student2 Status = " + st2.isGood);
		System.out.println("________________________________________");
		
	}

}

//creation STundet class to create a student Object
class Student{
	// we can store student information 
	public String name;
	public int age;
	public int marks;
	public boolean isGood;
}
