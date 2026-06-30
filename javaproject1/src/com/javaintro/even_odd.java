package com.javaintro;
import java.util.Scanner;
public class even_odd {
	public static void main(String[]args) {
		System.out.println("Enter the number:");
		Scanner sc=new Scanner(System.in);
		int number=sc.nextInt();
		if(number%5==0) {
			System.out.println(number +"/5 is"+(number/5));
		}
		else {
			System.out.println("Number is not divided by 5");
		}
		sc.close();
	}

}
