package com.inherit.practice12.DeliveryMgmt;

public class BikePartner extends DeliveryPartner{

	public double fuelAllowancePerOrder= 10.0;
	
	public double calculateTotalEarnings(int totalOrders) {
		return totalOrders * (fuelAllowancePerOrder + basePayPerOrder);
	}
}
