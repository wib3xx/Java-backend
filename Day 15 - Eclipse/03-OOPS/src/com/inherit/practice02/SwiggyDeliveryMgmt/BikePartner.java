package com.inherit.practice02.SwiggyDeliveryMgmt;

public class BikePartner extends DeliveryPartner{

	int fuelAllowance = 10;
	
	public double calculatetotalEarnings(int orderCompleted) {
		return orderCompleted * (basePayPerOrder + fuelAllowance );
	}
	
}
