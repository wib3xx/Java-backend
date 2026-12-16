package com.inherit.practice05.FlipcartDeliveryMgmt;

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
	
	public void assignment() {
		System.out.println("Delivery Partner "+ partnerName + " has been assigned!, Partner ID: "+ partnerId);
	}
	
	public void completeOrder() {
		System.out.println("Order Status: Order has been packed. Base Pay per order: Rs." + basePayPerOrder);
	}
	
}
