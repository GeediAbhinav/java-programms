package com.javaintro;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		String rev="";
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the name:");
		String str=sc.next();
		for(int i=str.length()-1;i>=0;i--) {
			rev=rev+str.charAt(i);
			
		}
		if(rev.equals(str)) {
			System.out.println("it is  palindrome");
		}else {
			System.out.println("it is not palindrome");
		}

	}

		
}
