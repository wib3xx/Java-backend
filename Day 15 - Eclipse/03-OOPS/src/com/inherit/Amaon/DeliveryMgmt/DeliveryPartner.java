package com.inherit.Amaon.DeliveryMgmt;

public class DeliveryPartner {

	private String partnerId;
	private String partnerName;
	
	public String getPartnerId() {
		return partnerId;
	}

	public void setPartnerId(String partnerId) {
		this.partnerId = partnerId;
	}

	public String getPartnerName() {
		return partnerName;
	}

	public void setPartnerName(String partnerName) {
		this.partnerName = partnerName;
	}

	protected double basePayPerOrder = 30.0;
	
	public void assignOrder() {
		System.out.println("Partner "+ partnerName + " has been assigned for Delivery. PartnerID:"+ partnerId);
		
	}
	
	public void completeOrder() {
		System.out.println("Order has been completed! Base pay per Order: Rs."+ basePayPerOrder);
	}
}

