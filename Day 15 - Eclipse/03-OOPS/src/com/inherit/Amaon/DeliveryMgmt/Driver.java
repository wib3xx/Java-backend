package com.inherit.Amaon.DeliveryMgmt;

public class Driver {

	public static void main(String[] args) {
		DeliveryPartner dp = new DeliveryPartner();
		dp.setPartnerName("Reddy");
		dp.setPartnerId("AMA1");
		System.out.println("--------------- Delivery Partner Status ----------------");
		dp.assignOrder();
		dp.completeOrder();
		
		BikePartner bp = new BikePartner();
		bp.setPartnerName("Rohit");
		bp.setPartnerId("AMA2");
		System.out.println("\n--------------- Bike Partner Status ----------------");
		bp.assignOrder();
		bp.completeOrder();
		double calculateBikeEarnings = bp.calculateTotalEarnings(5);
		System.out.println("Total Bike Earnings: Rs."+ calculateBikeEarnings);
		
		EvPartner ev = new EvPartner();
		ev.setPartnerId("AMA3");
		ev.setPartnerName("Miks");
		System.out.println("\n--------------- E-V Partner Status ----------------");
		ev.assignOrder();
		ev.completeOrder();
		double calculateEvEarnings = ev.calculateTotalEarnings(5);
		System.out.println("EV Earnings without Incentives: Rs."+ calculateEvEarnings);
		double evIncentives = ev.greenDel;
		System.out.println("Total Green Incentives: Rs."+ evIncentives);
		double totalEvEarnings = evIncentives + calculateEvEarnings;
		System.out.println("\nTotal Ev Bike Earnings with Green Incentives: Rs."+ totalEvEarnings);
		
		
		
	}
}
