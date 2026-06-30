package com.javaintro;

public class garbarge {
@Override
protected void finalize() throws Throwable {
	System.out.println("garbage collected");
	}
public static void main(String[]args) {
	garbarge e1=new garbarge();
	System.out.println(e1);
	garbarge e2=new garbarge();
	System.out.println(e2);
	garbarge e3=new garbarge();
	System.out.println(e3);
	e1=null;
	e2=null;
	System.gc();
	
}

}
