package com.kodewala.practice53;

import java.util.HashSet;

public class ServerRegistrationManager {

	public static void main(String[] args) {
		// Create a HashSet of server IDs
        HashSet<String> serverIds = new HashSet<>();

        // Add 5 server IDs
        serverIds.add("SRV101");
        serverIds.add("SRV102");
        serverIds.add("SRV103");
        serverIds.add("SRV104");
        serverIds.add("SRV105");
        
        // Print all registered server IDs
        System.out.println(serverIds);
        
     // Add one duplicate server ID
        serverIds.add("SRV103");
        
        // 5. Check whether SRV103 exists
        boolean b = serverIds.contains("SRV103");
        System.out.println(b);
        
        // 6. Print total number of registered serversF
        System.out.println(serverIds.size());
        

	}

}
