package com.kodewala.hashmap.practice;

import java.util.HashMap;
import java.util.Map.Entry;

public class ThreatIPClassification {

	public static void main(String[] args) {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("192.168.1.10", "HIGH");
        map.put("192.168.1.11", "LOW");
        map.put("192.168.1.12", "MEDIUM");
        map.put("192.168.1.13", "HIGH");
        map.put("192.168.1.14", "LOW");
        map.put("192.168.1.15", "MEDIUM");
        map.put("192.168.1.16", "LOW");
        map.put("192.168.1.17", "HIGH");
        
        System.out.println(map.containsKey("192.168.1.10"));
        
        map.remove("192.168.1.12", "MEDIUM");
        
        for(Entry<String, String> entry: map.entrySet()) {
        		System.out.println(entry.getKey() +" "+ entry.getValue());
        }
	}

}
