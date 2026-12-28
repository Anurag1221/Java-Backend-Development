package com.kodewala.hashmap.practice;

import java.util.HashMap;

public class CloudIncidentDeduplicator {

	public static void main(String[] args) {

		String incidents[] = { "CPU_HIGH", "DISK_FULL", "CPU_HIGH", "TIMEOUT", "CPU_HIGH" };

		HashMap<String, Integer> map = new HashMap<String, Integer>();

		for (String incident : incidents) {
			// incident = incident.trim();
			map.put(incident, map.getOrDefault(incident, 0) + 1);
		}

		System.out.println(map);

	}

}
