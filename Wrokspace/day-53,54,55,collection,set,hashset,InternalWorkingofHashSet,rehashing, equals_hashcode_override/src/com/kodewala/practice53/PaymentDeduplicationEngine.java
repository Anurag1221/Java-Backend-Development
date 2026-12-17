package com.kodewala.practice53;

import java.util.HashSet;

public class PaymentDeduplicationEngine {

	public static void main(String[] args) {
		// 1. Create a HashSet of transaction IDs
		HashSet<String> transactionIds = new HashSet<>();

		// 2. Add 8 transaction IDs
		transactionIds.add("TXN1001");
		transactionIds.add("TXN1002");
		transactionIds.add("TXN1003");
		transactionIds.add("TXN1004");
		transactionIds.add("TXN1005");
		transactionIds.add("TXN1006");
		transactionIds.add("TXN1007");
		transactionIds.add("TXN1008");

		// 3. Receive a transaction request
		String newTransactionId = "TXN1005";

		if (transactionIds.contains(newTransactionId)) {
			
			 System.out.println("Duplicate Transaction");

		}
		else {

            // 6. Process new transaction
            System.out.println("Processing Transaction");

            transactionIds.add(newTransactionId);
        }

		// 7. Display total unique transactions
        System.out.println("Total Unique Transactions: " + transactionIds.size());
	}

}
