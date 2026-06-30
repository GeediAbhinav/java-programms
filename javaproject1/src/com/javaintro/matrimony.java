package com.javaintro;

import java.util.Scanner;

public class matrimony {

	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your name:");
		String name=sc.next();
		System.out.println("Enter your age:");
		int age=sc.nextInt();
		if(age>=21&&age<=30) {
			System.out.println("Enter your salary:");
			int salary=sc.nextInt();
			if(salary>=50000) {
				System.out.println("Are you graducate?yes:no");
				String eduction=sc.next();
				if(eduction.equalsIgnoreCase("yes")) {

					System.out.println("you are eligible for marriage");
				}else {
						System.out.println("you are not eligible for marriage");
					}
			}else {
						System.out.print("sorry");
			}}else {
						System.out.println("sorry your age does'nt match our profile");
					}
			
						
				}
				
			
		}

	


