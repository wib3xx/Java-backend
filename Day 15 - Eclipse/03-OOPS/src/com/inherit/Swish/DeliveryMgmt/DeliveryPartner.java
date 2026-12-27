package com.inherit.Swish.DeliveryMgmt;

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

	protected double basePayPerOrder;
	
	public void assignOrder() {
		System.out.println("Delivery partner"+ partnerName+ " has been assigned: ID:"+ partnerId);
	}
	
	public void completeOrder() {
		System.out.println("Order has been completed! Base pay per Order:Rs."+ basePayPerOrder);
	}
}
