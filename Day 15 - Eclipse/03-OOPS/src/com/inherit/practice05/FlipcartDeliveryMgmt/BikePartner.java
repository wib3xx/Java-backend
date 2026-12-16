package com.inherit.practice05.FlipcartDeliveryMgmt;

public class BikePartner extends DeliveryPartner{

	public double fuelAllowancePerOrder = 10.0;
	
	public double calculateTotalEarnings(int numberOfOrders) {
		return numberOfOrders*(fuelAllowancePerOrder + basePayPerOrder);
	}
	
}
