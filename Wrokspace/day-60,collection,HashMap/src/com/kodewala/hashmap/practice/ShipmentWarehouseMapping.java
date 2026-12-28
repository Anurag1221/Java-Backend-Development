package com.kodewala.hashmap.practice;

import java.util.HashMap;
import java.util.Map.Entry;

public class ShipmentWarehouseMapping {

	public static void main(String[] args) {
		HashMap<String, String> map = new HashMap<String, String>();
		// 2. Insert 8 shipment IDs with warehouse locations
        map.put("SHIP101", "Bangalore");
        map.put("SHIP102", "Mumbai");
        map.put("SHIP103", "Delhi");
        map.put("SHIP104", "Bangalore");
        map.put("SHIP105", "Hyderabad");
        map.put("SHIP106", "Pune");
        map.put("SHIP107", "Mumbai");
        map.put("SHIP108", "Chennai");
        
        map.put("SHIP103", "Kolkata");
        
        System.out.println(map.containsValue("Mumbai"));
        System.out.println(map.keySet());
        System.out.println(map.values());
        
        for(Entry<String, String> entry : map.entrySet()) {
        		System.out.println(entry.getKey() +" "+ entry.getValue());
        }

	}

}
