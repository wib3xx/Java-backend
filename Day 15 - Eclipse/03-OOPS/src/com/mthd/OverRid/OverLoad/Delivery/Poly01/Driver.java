package com.mthd.OverRid.OverLoad.Delivery.Poly01;

public class Driver{
	public static void main(String[] args) {
		Delivery del = new ExpressDelivery();//Parent class can refer child class an Object !! //Up casting
		del.estimateDelivery("Gujarat",  "Mumbai");
		
	}
	
}