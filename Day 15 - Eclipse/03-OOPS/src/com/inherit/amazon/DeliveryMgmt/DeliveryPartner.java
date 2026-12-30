package com.inherit.amazon.DeliveryMgmt;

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

	protected double basePayPerOrder = 30.00;
	
	public void assignOrder() {
		System.out.println("Partner "+ partnerName + " has been assigned. Partner ID:"+ partnerId);
	}
	
	public void completeOrder() {
		System.out.println("Order has been completed! Base pay Per Order Rs."+ basePayPerOrder); 
		
	}
}
