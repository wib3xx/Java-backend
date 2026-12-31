package com.inherit.amazon.DeliveryMgmt;

public class Delivery {

	public static void main(String[] args) {
		DeliveryPartner dp = new DeliveryPartner();
		dp.setPartnerName("Shetty");
		dp.setPartnerId("AMA1");
		System.out.println("------------------ Delivery Partner ----------------");
		dp.assignOrder();
		dp.completeOrder();
		
		BikePartner bp = new BikePartner();
		bp.setPartnerName("Karan");
		bp.setPartnerId("AMA2");
		System.out.println("\n------------------ Bike Partner ----------------");
		bp.assignOrder();
		bp.completeOrder();
		double calBikeEarnings = bp.calculateTotalEarnings(5);
		System.out.println(calBikeEarnings);
		
		EvPartner ev = new EvPartner();
		ev.setPartnerName("Rohit");
		ev.setPartnerId("AMA3");
		System.out.println("\n------------------ E-V Bike Partner -----------------");
		ev.assignOrder();
		ev.completeOrder();
		double calEvBikeEarnings = ev.calculateTotalEarnings(5);
		System.out.println(calEvBikeEarnings);
		ev.greenInit();
		
	}
}
