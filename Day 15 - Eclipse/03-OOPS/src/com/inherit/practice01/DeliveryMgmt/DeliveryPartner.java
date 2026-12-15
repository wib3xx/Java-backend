package com.inherit.practice01.DeliveryMgmt;

public class DeliveryPartner {

	private String partnerId;
	private String name;
	public String getPartnerId() {
		return partnerId;
	}
	public void setPartnerId(String partnerId) {
		this.partnerId = partnerId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	protected double basePayPerOrder = 30.0;
	
	public void loginShift() {
		System.out.println("Partner "+ name + " Logged into blinkit shift");
	}
	
	public void completeOrder() {
		System.out.println("Standard order delivered. Base pay: Rs. "+ basePayPerOrder);
	}
}
