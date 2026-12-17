package com.kodewala.practice53;

import java.util.ArrayList;
import java.util.HashSet;

public class DeliveryScanDeduplication {

	public static void main(String[] args) {
		// 1. Create a HashSet of shipment IDs
		HashSet<String> shipmentIds = new HashSet<>();

		// 2. Add 10 shipment IDs
		shipmentIds.add("SHP1001");
		shipmentIds.add("SHP1002");
		shipmentIds.add("SHP1003");
		shipmentIds.add("SHP1004");
		shipmentIds.add("SHP1005");
		shipmentIds.add("SHP1006");
		shipmentIds.add("SHP1007");
		shipmentIds.add("SHP1008");
		shipmentIds.add("SHP1009");
		shipmentIds.add("SHP1010");

		// 3. Include 3 duplicate shipment IDs
		shipmentIds.add("SHP1002");
		shipmentIds.add("SHP1005");
		shipmentIds.add("SHP1008");
		
		System.out.println("uniquck element: " +shipmentIds.size());
		
		System.out.println("Exist SHP1005" + shipmentIds.contains("SHP1005"));
		
		shipmentIds.remove("SHP1005");
		
		 // 7. Convert HashSet into ArrayList
        ArrayList<String> list = new ArrayList<>(shipmentIds);

        // 8. Print the ArrayList
        System.out.println("Shipment List: " + list);
	}

}
