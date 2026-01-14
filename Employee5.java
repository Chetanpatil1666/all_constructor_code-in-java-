package com.constructorex;

public class Employee5 {
	public class Employee{
		int eid; 
		String ename; 
		long salary; 
		
		public Employee(int id, String name , long salary)
		{
			this.eid=id; 
			this.ename=name; 
			this.salary=salary; 
		}
		void lap() {
			System.out.println(""+this.ename+this.eid+this.salary);

		}
		
	}

}
