package com.inherit.practice12.DeliveryMgmt;

public class Driver {

	public static void main(String[] args) {
		DeliveryPartner dp = new DeliveryPartner();
		dp.setPartnerName("Rohan");
		dp.setPartnerId("BLK1");
		System.out.println("-------------------- Delivery Partner Status -------------------");
		dp.assignOrder();
		dp.completeOrder();
		
		BikePartner bp = new BikePartner();
		bp.setPartnerName("Vijay");
		bp.setPartnerId("BLK2");
		System.out.println(" \n---------------------- Bike Partner Status ------------------------");
		bp.assignOrder();
		bp.completeOrder();
		double totalBikeEarnings = bp.calculateTotalEarnings(5);
		System.out.println("Total Bike Earnings: Rs."+ totalBikeEarnings);
		
		EvPartner ev = new EvPartner();
		ev.setPartnerName("Reddy");
		ev.setPartnerId("BLK3");
		System.out.println(" \n---------------------- Ev Partner Status ------------------------");
		ev.assignOrder();
		ev.completeOrder();
		double totalEvBikeEarnings = ev.calculateTotalEarnings(5);
		System.out.println("Total Ev Bike Earnings: Rs."+ totalEvBikeEarnings);
		ev.greenInit();

		
	}
}
