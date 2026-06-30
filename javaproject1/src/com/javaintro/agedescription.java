package com.javaintro;
import java.util.Scanner;
public class agedescription {
	public static void main(String[]args) {
		System.out.println("Enter your age:");
		Scanner sc=new Scanner(System.in);
		int age=sc.nextInt();
		if(age>=60) {
			System.out.println("senior citizen");
		} else if(age>=35 && age<60) {
		System.out.println("middle age");
	}else if(age>=20 && age<34) {
		System.out.println("young age");
	}else if(age>=13 && age<19) {
		System.out.println("teen age");
	}else if(age>=5 && age<12) {
		System.out.println("childen");
	}else {
		System.out.println("kids");
	}
	
	}
}
