package com.inherit.Ownly.DeliveryMgmt;

public class DeliveryPartner {

	private String partnerName;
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

	private String partnerId;
	
	protected double basePayPerDelivery = 30.0;
	
	public void assignOrder() {
		System.out.println("Partner "+ partnerName + " has been assigned for delivery! Partner ID:"+ partnerId);
	}
	
	public void completeOrder() {
		System.out.println("Order has been completed! Base Pay per Delivery Rs."+ basePayPerDelivery);
	}
	
}
