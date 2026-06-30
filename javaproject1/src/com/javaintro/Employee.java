package com.javaintro;

public class Employee {
	static String companyname;
	static String Location;
	String employee_name;
	float Salary;
	
	static {
		companyname="vcube_software_solution";
		Location="jntu";
	}
	

	public static void main(String[] args) {
		Employee e1= new Employee();
		Employee e2=new Employee();
		e1.employee_name="vishu";
		e1.Salary=65656;
		e2.employee_name="harsha";
		e2.Salary=65656.5f;
		System.out.println("companyname:"+companyname);
		System.out.println("company location:"+Location);
		System.out.println("employee_name:"+e1.employee_name);
		System.out.println("salary:"+e1.Salary);
		
		
		
		
		

	}

}
