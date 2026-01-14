package com.constructorex;

public class Patient {
 int pno; 
 String pname; 
 String pbloodgruop; 
 int page; 
 int pcontact; 
 String paddress; 
 
 public Patient (int no, String name, String boodgruop, int age, int contact,String address)
 {
	this.pno=no;
	 this.pname=name;
	 this.pbloodgruop="bloodgruop";
	 this.page=age;
	 this.pcontact=contact;
	 this.paddress=address;
	
 }

@Override
public String toString() {
	return "Patient [pno=" + pno + ", pname=" + pname + ", pbloodgruop=" + pbloodgruop + ", page=" + page
			+ ", pcontact=" + pcontact + ", paddress=" + paddress + "]";
}
 
}
