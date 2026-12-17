package com.kodewala.practice55;

import java.util.HashSet;

public class TransactionDeduplicationService {

	public static void main(String[] args) {
		HashSet<String> transactionIds = new HashSet<>();

		// Adding 8 unique transaction IDs
		transactionIds.add("TXN101");
		transactionIds.add("TXN102");
		transactionIds.add("TXN103");
		transactionIds.add("TXN104");
		transactionIds.add("TXN105");
		transactionIds.add("TXN106");
		transactionIds.add("TXN107");
		transactionIds.add("TXN108");

		// Adding 3 duplicate transaction IDs
		boolean result1 = transactionIds.add("TXN102");
		boolean result2 = transactionIds.add("TXN105");
		boolean result3 = transactionIds.add("TXN108");
		
		System.out.println(result1);
		System.out.println(result2);
		System.out.println(result3);
		System.out.println(transactionIds.size());
		
		// Adding 5 more unique transaction IDs
		transactionIds.add("TXN109");
		transactionIds.add("TXN110");
		transactionIds.add("TXN111");
		transactionIds.add("TXN112");
		transactionIds.add("TXN113");
		
		System.out.println(transactionIds.size());

	}

}
