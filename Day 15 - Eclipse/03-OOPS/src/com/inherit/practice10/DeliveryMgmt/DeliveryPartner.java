package com.inherit.practice10.DeliveryMgmt;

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
	
	protected double basePayPerDay = 30.0;
	
	public void assignOrder() {
		System.out.println("Delivery partner "+ partnerName +" has been assigned with Id:"+partnerId );
	}
	
	public void completedOrder() {
		System.out.println("Order has been completed! Base pay per day: Rs."+ basePayPerDay);
	}
}
