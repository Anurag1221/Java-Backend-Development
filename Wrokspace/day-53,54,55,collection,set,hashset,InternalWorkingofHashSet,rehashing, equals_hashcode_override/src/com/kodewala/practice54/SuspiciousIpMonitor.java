package com.kodewala.practice54;

import java.util.HashSet;

public class SuspiciousIpMonitor {

	public static void main(String[] args) {

		// Create HashSet of suspicious IP addresses
		HashSet<String> suspiciousIps = new HashSet<>();

		// Add 10 IP addresses (including duplicates)
		suspiciousIps.add("192.168.1.10");
		suspiciousIps.add("192.168.1.11");
		suspiciousIps.add("192.168.1.12");
		suspiciousIps.add("10.0.0.15");
		suspiciousIps.add("172.16.0.20");
		suspiciousIps.add("192.168.1.10");
		suspiciousIps.add("10.0.0.15");
		suspiciousIps.add("192.168.1.13");
		suspiciousIps.add("172.16.0.21");
		suspiciousIps.add("192.168.1.11");

		// Receive 5 new login IP addresses
		HashSet<String> newLoginIps = new HashSet<>();

		newLoginIps.add("192.168.1.20");
		newLoginIps.add("192.168.1.21");
		newLoginIps.add("10.0.0.25");
		newLoginIps.add("172.16.0.30");
		newLoginIps.add("192.168.1.22");

		// 4. Check which IPs are already suspicious
		for (String ip : newLoginIps) {

			if (suspiciousIps.contains(ip)) {
				System.out.println(ip + " is already suspicious");
			} else {
				System.out.println(ip + " is a new IP");
			}
		}

		// 5. Add new login IPs to suspicious collection
		suspiciousIps.addAll(newLoginIps);

		// 6. Print updated collection
		System.out.println("\nUpdated Suspicious IPs: " + suspiciousIps);
		 System.out.println("Total Unique Suspicious IPs: " + suspiciousIps.size());

	}

}
