package com.kodewala.TreeSetCompare.practice;

import java.util.Set;
import java.util.TreeSet;

class Shipment implements Comparable<Shipment>{

	private final String shipmentId;
	private final double temperature;

	public Shipment(String shipmentId, double temperature) {
		super();
		this.shipmentId = shipmentId;
		this.temperature = temperature;
	}
	
	@Override
	public int compareTo(Shipment s) {
		
		int result = Double.compare(s.temperature, this.temperature);
		
		if(result == 0) {
			
			return s.shipmentId.compareTo(this.shipmentId);
		}
		return result;
	}
	
	@Override
	public String toString() {
		
		return this.shipmentId +" "+ this.temperature;
	}

}

public class VaccineShipment {

	public static void main(String[] args) {
		
		Shipment s1 = new Shipment("VX-11", 4.5);
		Shipment s2 = new Shipment("VX-12", 8.9);
		Shipment s3 = new Shipment("VX-13", 2.1);
		Shipment s4 = new Shipment("VX-14", 8.9);
		
		Set<Shipment> set = new TreeSet<Shipment>();
		set.add(s1);
		set.add(s2);
		set.add(s3);
		set.add(s4);
		
		for(Shipment s: set) {
			System.out.println(s);
		}
	}

}
