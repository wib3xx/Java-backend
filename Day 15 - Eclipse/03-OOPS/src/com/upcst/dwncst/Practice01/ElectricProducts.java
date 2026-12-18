package com.upcst.dwncst.Practice01;
//Products is parent / super class
//Electric Products is child class
public class ElectricProducts extends Products{

	public static void main(String[] args) {
		
		ElectricProducts ep = new ElectricProducts(); //--> Basic object creation
		ElectricProducts ep1 = (ElectricProducts) new Products(); //Explicit Down casting
		Products p1 = new ElectricProducts(); //up-casting

		
	}
	
}
