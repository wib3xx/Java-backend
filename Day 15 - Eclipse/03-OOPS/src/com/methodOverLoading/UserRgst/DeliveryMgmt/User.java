package com.methodOverLoading.UserRgst.DeliveryMgmt;

public class User {

	public void userRegisteration(String email , int otp) {
		System.out.println("User registeration using email, Otp");
	}
	
	public void userRegisteration(double adhaarCard, int panCard) {
		System.out.println("User registeration using Aadhar, Pan card");
	}
	
	public void userRegistration(int drivingLicence, int voterId) {
		System.out.println("User registeration using DL, VoterID");
	}
}



//Method OverLoading - Having multiple versions of methods within same class.
//Rules : Should happen in same class
//Same param but different type args type, name, no, order
//no role of access  modifiers and return type 
//		static & private methods can be overloaded