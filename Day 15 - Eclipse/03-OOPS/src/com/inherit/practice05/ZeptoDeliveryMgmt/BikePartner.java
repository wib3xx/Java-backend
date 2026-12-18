package com.inherit.practice05.ZeptoDeliveryMgmt;

public class BikePartner extends ZeptoDeliveryPartner {

	double fuelAllowancePerOrder = 10.0;
	
	public double calculateTotalEarnings(int totalOrders) {
		return totalOrders * (basePayPerOrder + fuelAllowancePerOrder);
	}
}
