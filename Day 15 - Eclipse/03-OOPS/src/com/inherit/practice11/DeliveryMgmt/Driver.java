package com.inherit.practice11.DeliveryMgmt;

public class Driver {

	public static void main(String[] args) {
		DeliveryPartner dp = new DeliveryPartner();
		dp.setPartnerName("Arjun");
		dp.setPartnerId("BLK1");
		System.out.println("------------------- Delivery Partner Status -------------------");
		dp.assignOrder();
		dp.completeOrder();
		
		
		BikePartner bp = new BikePartner();
		bp.setPartnerName("Reddy");
		bp.setPartnerId("BLK2");
		System.out.println("\n------------------- Bike Partner Status -------------------");
		bp.assignOrder();
		bp.completeOrder();
		double calculateBikeEarnings = bp.calculateTotalEarnings(5);
		System.out.println("Total Bike partner earnings: Rs."+ calculateBikeEarnings);
		
		
		EvPartner ev = new EvPartner();
		ev.setPartnerName("Gopu");
		ev.setPartnerId("BLK3");
		System.out.println("\n------------------- E-V Partner Status -------------------");
		ev.assignOrder();
		ev.completeOrder();
		double calculateEvEarnings = ev.calculateTotalEarnings(5);
		System.out.println("Total EV Bike partner earnings: Rs."+ calculateEvEarnings);
		ev.greenInitiative();

	}
}
