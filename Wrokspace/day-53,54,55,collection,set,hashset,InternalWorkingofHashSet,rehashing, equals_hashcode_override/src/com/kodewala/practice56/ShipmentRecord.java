package com.kodewala.practice56;

import java.util.HashSet;
import java.util.Set;

class Shipment {

	String trackingNumber;
	String sourceLocation;
	String destinationLocation;

	public Shipment(String trackingNumber, String sourceLocation, String destinationLocation) {
		super();
		this.trackingNumber = trackingNumber;
		this.sourceLocation = sourceLocation;
		this.destinationLocation = destinationLocation;
	}

	@Override
	public boolean equals(Object obj) {

		Shipment ship = (Shipment) obj;
		return ship.trackingNumber.equals(this.trackingNumber);
	}

	@Override
	public int hashCode() {

		return this.trackingNumber.hashCode();
	}

}

public class ShipmentRecord {

	public static void main(String[] args) {
		Shipment s1 = new Shipment("TR101", "Bhopal", "Delhi");
		Shipment s2 = new Shipment("TR102", "Mumbai", "Pune");
		Shipment s3 = new Shipment("TR103", "Indore", "Bangalore");
		Shipment s4 = new Shipment("TR104", "Delhi", "Chennai");
		Shipment s5 = new Shipment("TR105", "Pune", "Hyderabad");
		Shipment s6 = new Shipment("TR106", "Bangalore", "Mumbai");

		Set<Shipment> set = new HashSet<Shipment>();
		set.add(s1);
		set.add(s2);
		set.add(s3);
		set.add(s4);
		set.add(s5);
		set.add(s6);
		
		System.out.println(set.size());
		
	}

}
