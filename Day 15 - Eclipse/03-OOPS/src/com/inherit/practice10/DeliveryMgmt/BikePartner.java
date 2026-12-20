package com.inherit.practice10.DeliveryMgmt;

public class BikePartner extends DeliveryPartner {

	double fuelAllowancePerDay = 10.0;
	
	public double calculateTotalEarnings(int totalOrders) {
		return totalOrders*(fuelAllowancePerDay + basePayPerDay);
	}
}
