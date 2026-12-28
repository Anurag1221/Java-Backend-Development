package com.kodewala.hashmap.practice;

import java.util.HashMap;
import java.util.Map.Entry;

public class PaymentRouteRegistry {

	public static void main(String[] args) {
		//String pay[] = { "UPI → UPI", "CARD → ROUTE_202", "WALLET → ROUTE_303", "UPI → ROUTE_404" };
		
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("UPI", "ROUTE_101");
		map.put("CARD", "ROUTE_202");
		map.put("WALLET", "ROUTE_303");
		map.put("UPI", "ROUTE_404");
		
		//System.out.println(map);
		
		for (Entry<String, String> entry : map.entrySet()) {
		    System.out.println(entry.getKey() + " → " + entry.getValue());
		}
		

	}

}
