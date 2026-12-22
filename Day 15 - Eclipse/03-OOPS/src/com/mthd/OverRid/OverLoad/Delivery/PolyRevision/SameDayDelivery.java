package com.mthd.OverRid.OverLoad.Delivery.PolyRevision;

public class SameDayDelivery extends Delivery {

	public void estimateTime(String src, String dest) {
		System.out.println("SameDayDelivery.estimateTime");
	}
}
