package com.kodewala.hashmap.practice;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class CloudServerRegionRegistry {

	public static void main(String[] args) {
		LinkedHashMap<String, String> map = new LinkedHashMap<String, String>();
		map.put("SRV101", "ap-south-1");
		map.put("SRV102", "us-east-1");
		map.put("SRV103", "eu-west-1");
		map.put("SRV104", "ap-south-1");
		map.put("SRV105", "us-west-1");
		map.put("SRV106", "eu-west-1");
		map.put("SRV107", "ap-southeast-1");
		map.put("SRV108", "ap-south-1");

		for (Entry<String, String> entry : map.entrySet()) {
			System.out.println(entry.getKey() + " " + entry.getValue());

		}
		
		map.remove("SRV106", "eu-west-1");
		
		map.put("SRV111", "eu-west-1");
		
		for (Entry<String, String> entry : map.entrySet()) {
			System.out.println(entry.getKey() + " " + entry.getValue());

		}

	}

}
