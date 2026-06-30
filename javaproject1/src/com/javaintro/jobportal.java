package com.javaintro;

import java.util.Scanner;

public class jobportal {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your name");
		String name=sc.next();
		System.out.println("Enter your age");
		int age=sc.nextInt();
		if(age>=21&&age<=55) {
			System.out.println("Enter your cgpa:");
			double cgpa=sc.nextDouble();
			if(cgpa>=6.5&&cgpa<=10) {
				System.out.println("do you know any programming language?(yes/no)");
				String programming_language=sc.next();
				if(programming_language.equalsIgnoreCase("yes")) {
					System.out.println("specify which programming language?(java/python)");
					String language=sc.next();
					if(language.equalsIgnoreCase("java")) {
						System.out.println("you are eligible for the job");
					}else {System.out.println("sorry we don't have python related jobs");
					}}else {System.out.println("good to go");
					}}else {System.out.println("sorry your cgpa is low");}
		}else {System.out.println("your age did'nt match our job role");
						
						
					}
					
					
				}
			
			
		}

	


