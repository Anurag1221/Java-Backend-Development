package com.kodewala.iterator.practice;

import java.util.ArrayList;
import java.util.HashMap;
//import java.util.HashSet;
import java.util.Iterator;
//import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class CloudHealthRegistry {

	public static void main(String[] args) {
		HashMap<String, String> servers = new HashMap<>();

		// Key = Server ID, Value = Server Status
		servers.put("SRV101", "HEALTHY");
		servers.put("SRV102", "DOWN");
		servers.put("SRV103", "WARNING");
		servers.put("SRV104", "HEALTHY");
		servers.put("SRV105", "HEALTHY");

		// using iterator
		Set<Entry<String, String>> set = servers.entrySet();
		Iterator<Entry<String, String>> itr = set.iterator();
		while (itr.hasNext()) {

			Entry<String, String> entry = itr.next();

			if (entry.getValue().equals("DOWN")) {
				itr.remove();
			}

			// System.out.println(entry.getKey() +" "+ entry.getValue());
		}
		System.out.println(servers);

		// using foreach loop
		for (Entry<String, String> entry : servers.entrySet()) {
			System.out.println(entry.getKey() + " " + entry.getValue());
		}

		// using for loop
		ArrayList<Entry<String, String>> entries = new ArrayList<>(servers.entrySet());

		for (int i = 0; i < entries.size(); i++) {
			Entry<String, String> entry = entries.get(i);

			System.out.println(entry.getKey() + " " + entry.getValue());
		}

	}

}
