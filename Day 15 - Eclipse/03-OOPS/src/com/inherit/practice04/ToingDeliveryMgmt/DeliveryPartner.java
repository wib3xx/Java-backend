package com.inherit.practice04.ToingDeliveryMgmt;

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

	protected double payPerOrder = 30.0;
	
	public void loginShift(){
		System.out.println("Partner "+ name + " has been assigned with Partner ID: "+ partnerId);
	}
	
	public void completeOrder() {
		System.out.println("Order has been Completed with Pay: "+ payPerOrder);
	}
}
