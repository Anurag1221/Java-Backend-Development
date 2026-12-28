package com.kodewala.iterator.practice;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map.Entry;

public class PaymentRetryQueue {

	public static void main(String[] args) {
		ArrayList<String> transactions = new ArrayList<>();

		transactions.add("SUCCESS_001");
		transactions.add("FAIL_002");
		transactions.add("SUCCESS_003");
		transactions.add("FAIL_004");
		transactions.add("SUCCESS_005");
		transactions.add("SUCCESS_006");
		transactions.add("FAIL_007");
		transactions.add("SUCCESS_008");
		transactions.add("FAIL_009");
		transactions.add("SUCCESS_010");

		// using for loop
//		for (int i = 0; i < transactions.size(); i++) {
//
//			System.out.println(transactions.get(i));
//		}

//		// using for
//		for (String str : transactions) {
//			System.out.println(str);
//		}

		// Using iterator
		Iterator<String> itr = transactions.iterator();

		while (itr.hasNext()) {

			String str = itr.next();

			if (str.startsWith("FAIL_")) {
				itr.remove();
			}
		}
		System.out.println(transactions);

	}

}
