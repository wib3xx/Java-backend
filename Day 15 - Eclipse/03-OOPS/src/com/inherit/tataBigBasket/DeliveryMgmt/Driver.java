package com.inherit.tataBigBasket.DeliveryMgmt;

public class Driver {

	public static void main(String[] args) {
		DeliveryPartner dp = new DeliveryPartner();
		dp.setPartnerName("Reddy");
		dp.setPartnerId("BB1");
		System.out.println("====================== Delivery Partner Status =====================");
		dp.assignOrder();
		dp.completeOrder();
		
		BikePartner bp =  new BikePartner();
		bp.setPartnerName("Shetty");
		bp.setPartnerId("BB2");
		System.out.println("====================== Bike Partner Status =====================");
		bp.assignOrder();
		bp.completeOrder();
		EvPartner ev = new EvPartner();
	}
}
