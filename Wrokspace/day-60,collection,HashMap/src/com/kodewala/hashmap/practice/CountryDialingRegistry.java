package com.kodewala.hashmap.practice;

import java.util.HashMap;
import java.util.Map.Entry;

public class CountryDialingRegistry {

	public static void main(String[] args) {
		HashMap<String, String> countryDialingMap = new HashMap<String, String>();
		countryDialingMap.put("IN", "+91"); // India
		countryDialingMap.put("US", "+1"); // United States
		countryDialingMap.put("UK", "+44"); // United Kingdom
		countryDialingMap.put("CA", "+1"); // Canada
		countryDialingMap.put("AU", "+61"); // Australia
		countryDialingMap.put("DE", "+49"); // Germany
		countryDialingMap.put("FR", "+33"); // France
		countryDialingMap.put("JP", "+81"); // Japan

		// 2. Insert duplicate key IN with a different dialing prefix
		countryDialingMap.put("IN", "+90");

		// 3. Insert duplicate value for two different country codes
		countryDialingMap.put("IT", "+39");
		countryDialingMap.put("ES", "+39");

		System.out.println(countryDialingMap.remove("JP", "+81"));

		System.out.println(countryDialingMap);

		//System.out.println(countryDialingMap.get("IN"));

		String prefix = countryDialingMap.get("IN");
		System.out.println("\nDialing Prefix of IN: " + prefix);
		
		System.out.println();
		for(Entry<String, String> entry : countryDialingMap.entrySet()) {
			
			System.out.println(entry.getKey() +" "+ entry.getValue());
		}

	}

}
