package com.kodewala.TreeSetCompare.practice;

import java.util.Set;
import java.util.TreeSet;

class Delivery implements Comparable<Delivery>{

	private final String deliveryId;
	private final String zoneCode;

	public Delivery(String deliveryId, String zoneCode) {
		super();
		this.deliveryId = deliveryId;
		this.zoneCode = zoneCode;
	}
	
	@Override
	public int compareTo(Delivery d) {
		
		int result = this.zoneCode.compareToIgnoreCase(d.zoneCode);
		
		if(result == 0) {
			return this.deliveryId.compareToIgnoreCase(d.deliveryId);
		}
		return result;
	}
	
	@Override
	public String toString() {
		
		return this.deliveryId +" "+ this.zoneCode;
	}

}

public class DroneDelivery {

	public static void main(String[] args) {
		Delivery d1 = new Delivery("D3", "blr-south");
		Delivery d2 = new Delivery("D2", "blr-east");
		Delivery d3 = new Delivery("D1", "BLR-East");
		
		Set<Delivery> deliveries = new TreeSet<Delivery>();
		deliveries.add(d1);
		deliveries.add(d2);
		deliveries.add(d3);
		
		for(Delivery d: deliveries) {
			System.out.println(d);
		}
	}

}
