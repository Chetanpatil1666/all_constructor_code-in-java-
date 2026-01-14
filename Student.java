package com.constructorex;

public class Student {
int sid; 
String sname;
int age; 
// no arg constuctor 
public Student()
{
	
	this.sid = 100;
	this.sname = "ABC";
	this.age = 70;
	System.out.println("The no-arg constuctor is called");

}
	public Student (int id , String name, int age)
	{  
		this.sid=id;
	this.sname=name;
	this.age=age;
	System.out.println("The parameterized constructor is called");
	


}
}
