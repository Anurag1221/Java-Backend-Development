package com.kodewala.hashmap.practice;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class PaymentTransactionStatusTracker {

	public static void main(String[] args) {
		LinkedHashMap<String, String> map = new LinkedHashMap<String, String>();
		map.put("TXN1001", "SUCCESS");
		map.put("TXN1002", "FAILED");
		map.put("TXN1003", "PENDING");
		map.put("TXN1004", "SUCCESS");
		map.put("TXN1005", "REFUNDED");
		map.put("TXN1006", "PENDING");
		map.put("TXN1007", "FAILED");
		map.put("TXN1008", "SUCCESS");
		map.put("TXN1009", "PENDING");
		map.put("TXN1010", "REFUNDED");

		// 4. Receive the same transaction ID again
		// 5. Update status without changing insertion position

		map.put("TXN1003", "SUCCESS");
		map.put("TXN1007", "REFUNDED");
		int count = 0;
		int count1 = 0;

		map.remove("REFUNDED");

		for (Entry<String, String> entry : map.entrySet()) {

			System.out.println(entry.getKey() + " " + entry.getValue());

			if (entry.getValue().equals("FAILED")) {
				count++;
			}
			if (entry.getValue().equals("SUCCESS")) {
				count1++;
			}

		}

		System.out.println("SUCCESS status counnt" + count);
		System.out.println("FAILED status counnt" + count1);

		System.out.println();
		Iterator<Entry<String, String>> itr = map.entrySet().iterator();

		while (itr.hasNext()) {
			Entry<String, String> entry = itr.next();

			if (entry.getValue().equals("REFUNDED")) {
				itr.remove();
			}
		}
		
		System.out.println(map);

	}

}
