package com.kodewala.practice54;

import java.util.HashSet;

public class ActiveSimRegistry {

	public static void main(String[] args) {
		// Create HashSet of SIM IDs
		HashSet<String> simIds = new HashSet<>();

		// Add 8 SIM IDs
		simIds.add("SIM101");
		simIds.add("SIM102");
		simIds.add("SIM103");
		simIds.add("SIM104");
		simIds.add("SIM105");
		simIds.add("SIM106");
		simIds.add("SIM107");
		simIds.add("SIM108");
		
		//remove inactive sim
		simIds.remove("SIM101");
		simIds.remove("SIM102");
		
		// Check whether SIM105 exists
        System.out.println("SIM105 exists: " + simIds.contains("SIM105"));
		
		System.out.println(simIds);

	}

}
