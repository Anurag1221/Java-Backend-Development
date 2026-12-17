package com.kodewala.practice53;

import java.util.HashSet;

public class BlockedIpRegistry {

	public static void main(String[] args) {
		
		 // 1. Create a HashSet of IP addresses
        HashSet<String> ipAddresses = new HashSet<>();

        // 2. Add 5 IP addresses
        ipAddresses.add("192.168.1.101");
        ipAddresses.add("192.168.1.102");
        ipAddresses.add("192.168.1.103");
        ipAddresses.add("192.168.1.104");
        ipAddresses.add("192.168.1.105");
        
     // 3. Add one duplicate IP address
        ipAddresses.add("192.168.1.103");
        
        // 4. Check whether 192.168.1.10 is blocked
        boolean isBlocked = ipAddresses.contains("192.168.1.10");
        System.out.println("Is IP Blocked: " + isBlocked);
        
        // 5. Remove an IP address after security approval
        boolean isRemoved = ipAddresses.remove("192.168.1.20");
        System.out.println("IP Removed: " + isRemoved);
        
        System.out.println("Exist 192.168.1.10: " +  ipAddresses.contains("192.168.1.10"));
        System.out.println(ipAddresses);
        
        // 6. Print all blocked IP addresses
        System.out.println("Final Blocked IPs: " + ipAddresses);

        System.out.println("Total Blocked IPs: " + ipAddresses.size());
	}

}
