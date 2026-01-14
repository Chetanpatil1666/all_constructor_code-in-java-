package com.constructorex;

public class EmployeeEx {
	int eid;
	String ename;
	String designation;
	int  esalary;
	String eproject;

	public EmployeeEx(int id, String name, String designation, int salary, String project) {
		this.eid = id;
		this.ename = name;
		this.designation = designation;
		this.esalary = salary;
		this.eproject = project;
	}
@Override
public String toString() {
	return "EmployeeEx [eid=" + eid + ", ename=" + ename + ", designation=" + designation + ", esalary=" + esalary
			+ ", eproject=" + eproject + "]";
}



 
 
}
