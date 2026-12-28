package com.kodewala.map.practice;

import java.util.HashMap;
import java.util.Map.Entry;

public class SubscriberLookupRegistry {

	public static void main(String[] args) {
		HashMap<String, String> subscribers = new HashMap<>();

		subscribers.put("2025550101", "Alice");
		subscribers.put("2025550102", "Bob");
		subscribers.put("2025550103", "Charlie");
		subscribers.put("2025550104", "David");
		subscribers.put("2025550105", "Emma");
		subscribers.put("2025550106", "Frank");
		subscribers.put("2025550107", "Grace");
		subscribers.put("2025550108", "Henry");
		
		String a1= subscribers.get("2025550101");
		System.out.println(a1);
		
		System.out.println(subscribers.containsKey("2025550103"));
		
		subscribers.remove("2025550103", "Charlie");
		
		System.out.println();
		for(Entry<String, String> entry : subscribers.entrySet()) {
			
			System.out.println(entry.getKey() +" "+ entry.getValue());
		}
		
	}

}
