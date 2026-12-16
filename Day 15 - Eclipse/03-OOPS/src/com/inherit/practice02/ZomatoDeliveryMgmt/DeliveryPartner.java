package com.inherit.practice02.ZomatoDeliveryMgmt;

public class DeliveryPartner {

	private String partnerName;
	private String partnerId;
	public String getPartnerName() {
		return partnerName;
	}

	public void setPartnerName(String partnerName) {
		this.partnerName = partnerName;
	}

	public String getPartnerId() {
		return partnerId;
	}

	public void setPartnerId(String partnerId) {
		this.partnerId = partnerId;
	}

	protected double basePayPerOrder = 30.0;
	
	public void loginShift() {
		System.out.println("Delivery Partner "+ partnerName +" has been assigned for delivery with Partner Id :"+ partnerId );
	}
	
	public void completedOrder() {
		System.out.println("Order has been completed. Base pay per order: Rs."+ basePayPerOrder);
	}
	
}
