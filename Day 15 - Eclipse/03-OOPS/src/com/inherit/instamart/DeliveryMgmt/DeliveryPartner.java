package com.inherit.instamart.DeliveryMgmt;

public class DeliveryPartner {

	private String partnerName;
	private String partnerId;
	
	protected double basePayPerOrder = 30.0;
	
	public void assignOrder() {
		System.out.println("Partner "+ partnerName + " has been assigned for delivery! Partner Id: "+ partnerId);
	}
	
	public void completeOrder () {
		System.out.println("Order has been Completed! Base Pay Per order Rs."+ basePayPerOrder);
	}
}
