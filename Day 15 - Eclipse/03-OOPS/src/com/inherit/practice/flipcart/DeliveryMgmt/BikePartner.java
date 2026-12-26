package com.inherit.practice.flipcart.DeliveryMgmt;

public class BikePartner extends DeliveryPartner{

	double fuelAllowancePerOrder = 10.0;
	
	public double calculateTotalEarnings(int totalOrders) {
		return totalOrders * (fuelAllowancePerOrder + basePayPerOrder);
	}
}
