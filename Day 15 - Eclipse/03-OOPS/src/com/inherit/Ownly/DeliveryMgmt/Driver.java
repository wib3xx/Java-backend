package com.inherit.Ownly.DeliveryMgmt;

public class Driver {

	public static void main(String[] args) {
		DeliveryPartner dp = new DeliveryPartner();
		dp.setPartnerName("Shetty");
		dp.setPartnerId("T1");
		System.out.println("--------------- Delivery Partner Status ---------------");
		dp.assignOrder();
		dp.completeOrder();
		
		BikePartner bp = new BikePartner();
		bp.setPartnerName("Reddy");
		bp.setPartnerId("T2");
		System.out.println("\n--------------- Bike Partner Status ---------------");
		bp.assignOrder();
		bp.completeOrder();
		double calculateBikeEarnings = bp.calculateTotalEarnings(5);
		System.out.println("Total Bike Partner earnings Rs."+ calculateBikeEarnings);
		
	    EvPartner ev = new EvPartner();
	    ev.setPartnerName("Rakesh");
	    ev.setPartnerId("T3");
		System.out.println("\n--------------- Ev Partner Status ---------------");
		ev.assignOrder();
		ev.completeOrder();
		double calculateEvEarnings = ev.calculateTotalEarnings(5);
		System.out.println("Total Ev Partner earnings Rs."+ calculateEvEarnings);
		ev.greenInitiative();
		
	}
}
