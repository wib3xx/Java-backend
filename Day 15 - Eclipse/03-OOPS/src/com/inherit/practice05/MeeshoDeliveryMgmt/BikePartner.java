package com.inherit.practice05.MeeshoDeliveryMgmt;

public class BikePartner extends DeliveryPartner {

	public double fuelAllowancePerOrder = 10.0;
	
	public double calculateTotalEarnings (int ordersDelivered) {
		return ordersDelivered*(fuelAllowancePerOrder + basePayPerOrder);
	}
}
