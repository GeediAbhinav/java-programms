package com.javaintro;

import java.util.Scanner;

public class FindFactor {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int number=sc.nextInt();
//		FindFactor(number);
		System.out.println("Enter number:");
	
	}
		static void factor(int n) {
			for(int i=1;i<n/2;i++) {
				if(n%i==0) {
					System.out.println(i);
				}
			
		}

	}

}
