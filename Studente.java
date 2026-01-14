package com.constructorex;

public class Studente {

	public static void main(String[] args) {
		Student s1 = new Student();
		System.out.println(s1.age + " " + s1.sname + " " + s1.sid);
		Student s2 = new Student();
		System.out.println(s2.age + " " + s2.sname + " " + s2.sid);
		Student s3 = new Student(101, "chetan", 22);
		System.out.println(s3.age + " " + s3.sname + " " + s3.sid);

	}

}




