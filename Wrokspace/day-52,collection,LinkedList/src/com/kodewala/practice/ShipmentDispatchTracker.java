package com.kodewala.practice;

import java.util.LinkedList;

public class ShipmentDispatchTracker {

	public static void main(String[] args) {
		// 1. Create a LinkedList of shipment IDs
		LinkedList<String> shipmentIds = new LinkedList<>();

		// 2. Add 5 shipment IDs
		shipmentIds.add("SHIP1001");
		shipmentIds.add("SHIP1002");
		shipmentIds.add("SHIP1003");
		shipmentIds.add("SHIP1004");
		shipmentIds.add("SHIP1005");
		
		shipmentIds.add(2, "SHIP1002.5");
		shipmentIds.remove(3);
		shipmentIds.indexOf("SHIP1002");
		shipmentIds.size();
		
		System.out.println(shipmentIds);
		

	}

}
