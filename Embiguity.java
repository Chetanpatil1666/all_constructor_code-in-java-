package com.constructorex;

public class Embiguity {
 public void print (int x ) {
	  System.out.println("int : " + x);
	  }
 public void print (double y ) {
	 System.out.println("double : " + y);
	 }
 public static void main(String[] args) {
	Embiguity e1=new Embiguity ();
	e1.print(5);
	e1.print(50);
	
	 
}
}
 