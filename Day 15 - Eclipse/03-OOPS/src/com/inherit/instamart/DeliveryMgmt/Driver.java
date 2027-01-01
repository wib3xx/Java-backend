package com.inherit.instamart.DeliveryMgmt;

public class Driver {

	public static void main(String[] args) {
		DeliveryPartner dp = new DeliveryPartner();
		dp.setPartnerName("Sarvagay");
		dp.setPartnerId("INS1");
		System.out.println("----------------- Delivery Partner Status ----------------");
		dp.assignOrder();
		dp.completeOrder();
		
		BikePartner bp = new BikePartner();
		bp.setPartnerName("Rishab");
		bp.setPartnerId("INS2");
		System.out.println("\n-------------------- Bike Partner Status --------------------");
		bp.assignOrder();
		bp.completeOrder();
		double calcBikeEarnings = bp.calcTotalEarnings(5);
		System.out.println("Total Bike Partner earns: Rs."+ calcBikeEarnings);
		
		EvPartner ev = new EvPartner();
		ev.setPartnerName("Shetty");
		ev.setPartnerId("INS3");
		System.out.println("\n------------------- EV Partner Status -------------------");
		ev.assignOrder();
		ev.completeOrder();
		double calcEvEarnings = ev.calcTotalEarnings(5);
		System.out.println("Total EV bike partner earns: Rs."+ calcEvEarnings);
		ev.greenInitiative();
	}
}
