package com.abstracts_interface_practice04;

public class Driver {

	public static void main(String[] args) {
		GoIbiboUser w1 = new GoIbiboUser();
		System.out.println("====================== GoIbibo Status ==================== ");
		w1.doBooking();
		w1.cancelBooking();
		w1.changeBooking();
		w1.updateEmail();
		w1.updatePhone();
		
		
		MakeMyTripUser w2 = new MakeMyTripUser();
		System.out.println("\n====================== MakeMyTrip Status ==================== ");
		w2.doBooking();
		w2.cancelBooking();
		w2.changeBooking();
		w2.updateEmail();
		w2.updatePhone();
		w2.iniRefund();
		
		AgodaUser w3 = new AgodaUser();
		System.out.println("\n====================== Agoda Status ==================== ");

		w3.doBooking();
		w3.cancelBooking();
		w3.changeBooking();
		w3.updateEmail();
		w3.updatePhone();
		w3.iniRefund();
	}
}
