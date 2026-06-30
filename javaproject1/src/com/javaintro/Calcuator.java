package com.javaintro;

import java.util.Scanner;

public class Calcuator {

	public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
String more;
do {
	System.out.println("======calculator=======");
	System.out.println("1.addition");
	System.out.println("2.subtraction");
	System.out.println("3.multiplication");
	System.out.println("4.division");
	System.out.println("5.modules");
	System.out.println("choose operation");
	int operation=sc.nextInt();
	System.out.println("Enter a number:");
	int a=sc.nextInt();
	System.out.println("Enter another number:");
	int b=sc.nextInt();
	switch(operation) {
	case 1:System.out.println("addition:"+(a+b));break;
	case 2:System.out.println("subtraction:"+(a-b));break;
	case 3:System.out.println("multiplication:"+(a*b));break;
	case 4:if(b!=0)System.out.println("Division:"+(a/b));
	else{ System.out.println("cannot be divided by zero");}break;
	case 5:if(b!=0)System.out.println("modules:"+(a%b));
	else{System.out.println("cannot be module with zero");}break;
	default:System.out.println("invalid operator");
	}
	System.out.print("Do you want to continue?(yes/no)");
	more=sc.next();
}while(more.equalsIgnoreCase("yes"));
	System.out.println("Thank you");




	}

}
