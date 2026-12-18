package com.inherit.practice05.InstamartDeliveryMgmt;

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

	protected double payPerOrder = 10.0;
	
	public void assignShift() {
		System.out.println("Partner "+ partnerName + " has been assigned with Partner Id:"+ partnerId);
	}
	
	public void completeOrder() {
		System.out.println("Order has been completed! Pay: Rs."+ payPerOrder);
	}
	
	
}
