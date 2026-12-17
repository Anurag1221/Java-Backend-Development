package com.kodewala.practice54;

import java.util.HashSet;

public class ServerRegistrationManager {

	public static void main(String[] args) {
		// Create a HashSet of server IDs
		HashSet<String> serverIds = new HashSet<>();

		// Add 8 server IDs
		serverIds.add("SRV101");
		serverIds.add("SRV102");
		serverIds.add("SRV103");
		serverIds.add("SRV104");
		serverIds.add("SRV105");
		serverIds.add("SRV106");
		serverIds.add("SRV107");
		serverIds.add("SRV108");
		
		//duplicate
		serverIds.add("SRV106");
		serverIds.add("SRV107");
		serverIds.add("SRV108");
		
		System.out.println(serverIds);
		System.out.println(serverIds.size());

	}

}
