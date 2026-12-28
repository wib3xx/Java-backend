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
		System.out.println("\n====================== Bike Partner Status =====================");
		bp.assignOrder();
		bp.completeOrder();
		double totalBikeEarnings = bp.calculateTotalEarnings(5);
		System.out.println("Bike partner earns: Rs."+ totalBikeEarnings);
		
		EvPartner ev = new EvPartner();
		ev.setPartnerName("Rohit");
		ev.setPartnerId("BB3");
		System.out.println("\n======================E-V Bike Partner Status =====================");
		ev.assignOrder();
		ev.completeOrder();
		double  totalEvBikeEarnings = ev.calculateTotalEarnings(5);
		System.out.println("Bike partner earns: Rs."+ totalEvBikeEarnings);
	}
}
