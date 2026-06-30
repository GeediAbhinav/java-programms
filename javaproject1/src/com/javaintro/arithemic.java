package com.javaintro;

import java.util.Scanner;

public class arithemic {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		int a=sc.nextInt();
		System.out.println("Enter another number");
		int b=sc.nextInt();
		System.out.println("enter the arithmetic symbol");
		
		String symb=sc.next();
//		System.out.println(symb);
		double result=0;
		switch(symb) {
		case"+"->result=a+b;
		case"-"->result=a-b;
		case"*"->result=a*b;
		case"/"->result=a/b;
		case"%"->result=a%b;
		default->System.out.println("wrong opertor");
		
		}
		System.out.println(result);
			

	}

}
