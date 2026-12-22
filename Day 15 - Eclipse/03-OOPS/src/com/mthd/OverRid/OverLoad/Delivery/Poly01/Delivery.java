package com.mthd.OverRid.OverLoad.Delivery.Poly01;

public class Delivery {

	public void estimateDelivery (String source, String desti) {
		System.out.println("Delivery.estimateTime");
	}
	
}


 class ExpressDelivery extends Delivery{
	
	 @Override
	 
	 public void estimateDelivery(String source, String desti) {
		System.out.println("ExpressDelivery.estimateTime");   //OverRidden
	}
}
 
 

 
