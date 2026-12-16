package com.inherit.practice02.ZomatoDeliveryMgmt;

public class BikePartner extends DeliveryPartner{
	
	double fuelAllowance = 10.0;
	
	public double calculateTotalEarnings(int orderCompleted) {
		return orderCompleted * (basePayPerOrder + fuelAllowance);
	}

}
