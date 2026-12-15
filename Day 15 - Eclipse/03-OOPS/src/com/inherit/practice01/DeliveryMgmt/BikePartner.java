package com.inherit.practice01.DeliveryMgmt;

public class BikePartner extends DeliveryPartner{

	int fuelAllowancePerOrder = 10;
	
	public double calculateTotalEarning(int orderCompleted) {
		return orderCompleted * (basePayPerOrder + fuelAllowancePerOrder);
	}
}
