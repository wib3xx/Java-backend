package com.inherit.practice02.SwiggyOneDeliveryMgmt;

public class BikePartner extends DeliveryPartner{

	double fuelAllowancePerOrder = 10.0;
	
	public double calculateTotalEarnings(int totalOrder) {
		return totalOrder* (fuelAllowancePerOrder + basePayPerOrder);
	}
}
