package com.inherit.practice05.MeeshoDeliveryMgmt;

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
		System.out.println("Partner "+ partnerName + " has been assigned for delivery, PartnerID: "+ partnerId);
		
	}
	
	public void completeOrder() {
		System.out.println("Order has been completed: Base Pay Per Order: Rs."+ basePayPerOrder);
	}
}
