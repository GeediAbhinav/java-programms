package com.javaintro;

public class student {
	static int id;
	String name;
	String address;
	int age;
	public static void main(String[]args) {
		student st1=new student();
		id=1;
		st1.age=22;
		st1.name="ram";
		st1.address="kphb";
		System.out.println("st1 id is:"+id);
		System.out.println("st1 age is:"+st1.age);
		System.out.println("st1 name is:"+st1.name);
		System.out.println("st1 address is:"+st1.address);


		student st2=new student();
		id=2;
		st2.age=21;
		st2.name="raj";
		st2.address="jntu";
		System.out.println("st2 id is:"+id);
		System.out.println("st2 age is:"+st2.age);
		System.out.println("st2 name is:"+st2.name);
		System.out.println("st2 address is:"+st2.address);




	}
		

}
