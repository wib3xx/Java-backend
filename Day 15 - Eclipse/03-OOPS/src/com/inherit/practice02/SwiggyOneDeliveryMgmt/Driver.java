package com.inherit.practice02.SwiggyOneDeliveryMgmt;

public class Driver {

	public static void main(String[] args) {
		System.out.println("------------------ Swiggy One ------------------");
		DeliveryPartner dp = new DeliveryPartner();
		dp.setPartnerName("Rakesh");
		dp.setPartnerId("Swiggy1");
		System.out.println("\n----------------- Delivery Partner Status -----------------");
		dp.assignOrder();
		dp.completeOrder();
		
		
		BikePartner bp = new BikePartner();
		bp.setPartnerName("Pawan");
		bp.setPartnerId("Swiggy2");
		System.out.println("\n----------------- Bike Partner Status -----------------");
		bp.assignOrder();
		bp.completeOrder();
		double calculateBikeEarnings = bp.calculateTotalEarnings(5);
		System.out.println("Total Bike earnings: Rs."+ calculateBikeEarnings);

		ElectricVehiclePartner ev = new ElectricVehiclePartner();
		ev.setPartnerName("Anna");
		ev.setPartnerId("Swiggy3");
		System.out.println("\n----------------- E-V Partner Status -----------------");
		ev.assignOrder();
		ev.completeOrder();
		double calculateEvBikeEarnings = ev.calculateTotalEarnings(6);
		System.out.println("Total E-V Bike earnings: Rs."+ calculateEvBikeEarnings);
		ev.greenInitiative();

	}
}
