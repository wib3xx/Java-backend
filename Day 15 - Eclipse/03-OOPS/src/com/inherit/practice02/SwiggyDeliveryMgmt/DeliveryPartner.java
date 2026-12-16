package com.inherit.practice02.SwiggyDeliveryMgmt;

public class DeliveryPartner {

	private String name;
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPartnerId() {
		return partnerId;
	}

	public void setPartnerId(String partnerId) {
		this.partnerId = partnerId;
	}

	private String partnerId;
	protected double basePayPerOrder = 25.0;
	
	
	public void loginShift() {
		System.out.println("Delivery partner "+ name +" with Partner ID: "+partnerId+" has been assigned delivery");
	}
	
	public void completeOrder() {
		System.out.println("Standard Delivery Completed. Base pay Rs."+ basePayPerOrder);
	}
}
