package com.inherit.practice04.ToingDeliveryMgmt;

public class BikePartner extends DeliveryPartner{

	public double fuelAllowance = 10.0;
	
	public double calculateTotalEarnings(int orderDelivered ) {
		return orderDelivered * (fuelAllowance + payPerOrder);
	}
}
