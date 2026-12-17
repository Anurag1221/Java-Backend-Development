package com.kodewala.practice54;

import java.util.HashSet;

public class ShipmentDuplicateDetector {

	public static void main(String[] args) {
		// Create HashSet
		HashSet<String> shipmentIds = new HashSet<>();

		int duplicateCount = 0;

		// Add 10 shipment IDs (including 4 duplicates)

        if (!shipmentIds.add("SHIP101")) {
            duplicateCount++;
        }
        
        if (!shipmentIds.add("SHIP102")) {
            duplicateCount++;
        }
        
        if (!shipmentIds.add("SHIP103")) {
            duplicateCount++;
        }
        
        if (!shipmentIds.add("SHIP104")) {
            duplicateCount++;
        }
        
        if (!shipmentIds.add("SHIP105")) {
            duplicateCount++;
        }
        
        if (!shipmentIds.add("SHIP104")) {
            duplicateCount++;
        }
        
        if (!shipmentIds.add("SHIP101")) {
            duplicateCount++;
        }
        
        if (!shipmentIds.add("SHIP106")) {
            duplicateCount++;
        }
        
        if (!shipmentIds.add("SHIP104")) {
            duplicateCount++;
        }
        
        // Print unique shipment IDs
        System.out.println("Unique Shipment IDs: " + shipmentIds);

        // Print duplicate count
        System.out.println("Duplicate entries ignored: " + duplicateCount);
	}

}
