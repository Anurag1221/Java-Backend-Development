package com.kodewala.iterator.practice;

import java.util.HashSet;
import java.util.Iterator;

import com.kodewala.iterator.iteratorList;

public class NetworkAccessMonitor {

	public static void main(String[] args) {
		HashSet<String> ipAddresses = new HashSet<>();

		// Insert 10 IP addresses
		ipAddresses.add("192.168.1.1");
		ipAddresses.add("192.168.1.2");
		ipAddresses.add("192.168.1.3");
		ipAddresses.add("192.168.1.1"); // Duplicate
		ipAddresses.add("192.168.1.4");
		ipAddresses.add("192.168.1.5");
		ipAddresses.add("192.168.1.2"); // Duplicate
		ipAddresses.add("192.168.1.6");
		ipAddresses.add("192.168.1.7");
		ipAddresses.add("192.168.1.3"); // Duplicate
		ipAddresses.add("192.168.1.10");

//		Iterator<String> itr = ipAddresses.iterator();
//		while (itr.hasNext()) {
//
//			String ip = itr.next();
//			System.out.println(ip);
//		}

		Iterator<String> itr1 = ipAddresses.iterator();

		while (itr1.hasNext()) {

			String ip = itr1.next();

			if (ip.equals("192.168.10")) {
				itr1.remove();
			}
		}

		System.out.println(ipAddresses);

	}

}
