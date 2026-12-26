package com.inherit.practice.flipcart.DeliveryMgmt;

public class Driver {

	public static void main(String[] args) {
		DeliveryPartner dp = new DeliveryPartner();
		dp.setPartnerName("Reddy");
		dp.setPartnerId("FLP1");
		System.out.println("------------------ Delivery Partner Status ------------------");
		dp.assignOrder();
		dp.completeOrder();
		
		
		BikePartner bp = new BikePartner();
		bp.setPartnerName("Shetty");
		bp.setPartnerId("FLP2");
		System.out.println("\n------------------ Bike Partner Status ------------------");
		bp.assignOrder();
		bp.completeOrder();
		double calculateBikeEarnings = bp.calculateTotalEarnings(5);
		System.out.println("Bike Partner Earns:Rs."+ calculateBikeEarnings);
		
		EvPartner ev = new EvPartner();
		ev.setPartnerName("Rakesh");
		ev.setPartnerId("FLP3");
		System.out.println("\n------------------- Ev Partner Status -------------------");
		ev.assignOrder();
		ev.completeOrder();
		double calculateEvEarnings = ev.calculateTotalEarnings(5);
		System.out.println("Ev partner earns Rs."+ calculateEvEarnings);
		ev.greenInit();
		
		
	}
}
