package com.javaintro;

import java.util.Scanner;

public class GroceryBill {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		double totalcost=0;
		String more;
		System.out.println("Welcome to Grocery Mart");
		System.out.println("Select the iteam to purchase");
		do{
			System.out.println("\n===grocery items==");
			System.out.println("1.Rice");
		    System.out.println("2.soaps");
		System.out.println("3.oil");
		System.out.println("4.sugar");
		System.out.println("select category:");
		int category=sc.nextInt();
		switch(category) {
		case 1:
			System.out.println("available brands");
			System.out.println("1.indian rice -69/kg");
			System.out.println("2.daawat -86/kg");
			System.out.println("Select the rice brand");
			int ricebrand=sc.nextInt();
			System.out.println("Enter number of kgs:");
			long riceQty=sc.nextLong();
			switch(ricebrand) {
			case 1:totalcost+=69*riceQty;break;
			case 2:totalcost+=86*riceQty;break;
			default:System.out.println("sorry not available at this moment");
			}break;
		case 2:
			System.out.println("available brands");
			System.out.println("1. santoor-43.0/kg");
			System.out.println("2.dove -45.2/kg");
			System.out.println("Select the brand");
			int soapbrand=sc.nextInt();
			System.out.println("Enter number of pics:");
			long soapQty=sc.nextLong();
			switch(soapbrand) {
			case 1:totalcost+=43*soapQty;break;
			case 2:totalcost+=45*soapQty;break;
			default:System.out.println("sorry not available at this moment");
			}break;
		case 3:
			System.out.println("available brands");
			System.out.println("1.sunflower -130/kg");
			System.out.println("2.freedom -140/kg");
			System.out.println("Select the brand");
			int oilbrand=sc.nextInt();
			System.out.println("Enter number of liters:");
			long oilQty=sc.nextLong();
			switch(oilbrand) {
			case 1:totalcost+=130*oilQty;break;
			case 2:totalcost+=140*oilQty;break;
			default:System.out.println("sorry not available at this moment");
			}break;
		case 4:
			System.out.println("available brands");
			System.out.println("1.madura sugar -35/kg");
			System.out.println("2.no1.sugar -38/kg");
			System.out.println("Select the brand");
			int sugarbrand=sc.nextInt();
			System.out.println("Enter number of kgs:");
			long sugarQty=sc.nextLong();
			switch(sugarbrand) {
			case 1:totalcost+=35*sugarQty;break;
			case 2:totalcost+=38*sugarQty;break;
			default:System.out.println("sorry not available at this moment");
			}break;
			default:System.out.println("invalid option");
			
		}
		System.out.println("Do you want more(yes/no):");
		more=sc.next();
		

		}while(more.equalsIgnoreCase("yes"));
		System.out.println("Total Bill="+totalcost);
		int discount;
		if(totalcost>=1000) {
		System.out.println("Total Bill after 5% Discount"+(totalcost*0.95));
		}
		

	}

}
