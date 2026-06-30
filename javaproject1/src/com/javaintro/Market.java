package com.javaintro;

import java.util.Scanner;

public class Market {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("welcome to the market");
		System.out.println("choose veg/fruits:");
		String market= sc.next();
		switch(market) {
		case"veg":System.out.println("1.palakura");
		System.out.println("2.bendakaya");
		System.out.println("3.dondakaya");
		System.out.println("4.onion");
		System.out.println("5.chamagada");
		int veg=sc.nextInt();
		switch(veg) {
		case 1:System.out.println("palakura packed");break;
		case 2:System.out.println("2.bendakaya");break;
		case 3:System.out.println("3.dondakaya");break;
		case 4:System.out.println("4.onion");break;
		case 5:System.out.println("5.chamagada");break;

		}break;
		case"fruit":System.out.println("1.orange");
		System.out.println("2.mango");
		System.out.println("3.banana");
		System.out.println("4.apple");
		System.out.println("5.kiwi");
		int fruit=sc.nextInt();
		switch(fruit) {
		case 1:System.out.println("orange packed");break;
		case 2:System.out.println("2.mango packed");break;
		case 3:System.out.println("3.banana packed");break;
		case 4:System.out.println("4.apple packed");break;
		case 5:System.out.println("5.kiwi packed");break;

		}break;
		
		}

	}

}
