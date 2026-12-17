package com.kodewala.practice55;

import java.util.HashSet;

public class CloudServerRegistry {

	public static void main(String[] args) {
		HashSet<String> serverIds = new HashSet<String>(20);

		// default capacity of hashset = 16
		// load factor = 0.75% of hashset capacity -> 12
		// thresh hold = 12

		serverIds.add("SRV101");
		serverIds.add("SRV102");
		serverIds.add("SRV103");
		serverIds.add("SRV104");
		serverIds.add("SRV105");
		serverIds.add("SRV106");
		serverIds.add("SRV107");
		serverIds.add("SRV108");
		serverIds.add("SRV109");
		serverIds.add("SRV110");
		serverIds.add("SRV111");
		serverIds.add("SRV112");
		serverIds.add("SRV113"); // New capacity = 32 //// New threshold = 24
		serverIds.add("SRV114");
		serverIds.add("SRV115");
		serverIds.add("SRV116");
		System.out.println(serverIds);
		System.out.println(serverIds.size());		

	}

}
