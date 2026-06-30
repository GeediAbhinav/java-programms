package com.javaintro;

import java.util.Scanner;

public class witch_restarurant {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Welcome to the restaurant");
		System.out.println("Would you like to have veg or nonveg:");
		String category=sc.next();
		switch(category) {
		case"veg":System.out.println("1.panner curry");
		System.out.println("2.pappu");
		System.out.println("3.veg mixed biryani");
		System.out.println("4.gobbi fried rice");
		System.out.println("Select the above option");

		int veg=sc.nextInt();
		switch(veg) {
		case 1:
		System.out.print("panner curry ordered");break;
		case 2:
			System.out.println("pappu ordered");break;
		case 3:
			System.out.println("mixed biryani ordered");break;
		case 4:
			System.out.println("gobbi fried rice ordered");break;
		} break;
		case"nonveg":
			System.out.println("1.chicken curry");
		System.out.println("2.mutton curry");
		System.out.println("3.Dum chicken biryani");
		System.out.println("4.fish fry");
		System.out.println("select the option");

		int nonveg=sc.nextInt();
		switch(nonveg) {
		case 1:
		System.out.println("chicken curry ordered");break;
		case 2:
			System.out.println("mutton curry ordered");break;
		case 3:
			System.out.println("Dum biryani ordered");break;
		case 4:
			System.out.println("fish fry ordered");break;
		
					
		}break;
		}

		
	}

}
