package com.upcst.dwncst.mthd.overrid.Practice01;

public class Product {

	private String name;
	private String disc;
	
	public void displayDetails(){
		System.out.println("This is Generic Product");
	}
}

 class ElectronicProduct extends Product{
	private String color;
	private String type;
	
	public void displayDetails(){
		System.out.println("This is an Electronic Product");
	}
}                       //Method Overriding
 
 class Driver{
	 public static void main(String[] args) {
		 ElectronicProduct ep = new ElectronicProduct();
		 ep.displayDetails();
	}
	
 }
