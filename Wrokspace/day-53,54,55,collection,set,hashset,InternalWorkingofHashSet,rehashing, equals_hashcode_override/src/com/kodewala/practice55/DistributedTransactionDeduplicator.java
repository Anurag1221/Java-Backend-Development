package com.kodewala.practice55;

import java.util.HashSet;
import java.util.Set;

class ProcessTransaction {

	String transactionId;
	String gatewayId;
	double amount;
	String region;
	// private Object amount;

	public ProcessTransaction(String transactionId, String gatewayId, double amount, String region) {
		super();
		this.transactionId = transactionId;
		this.gatewayId = gatewayId;
		this.amount = amount;
		this.region = region;
	}

	@Override
	public boolean equals(Object obj) {

		ProcessTransaction pT = (ProcessTransaction) obj;
		return pT.transactionId.equals(this.transactionId);
	}

	public int hashCode() {

		return this.transactionId.hashCode();
	}

}

public class DistributedTransactionDeduplicator {

	public static void main(String[] args) {
		// Initial capacity = 16
		// Default load factor = 0.75
		Set<ProcessTransaction> transactions = new HashSet<ProcessTransaction>(16);

		// Add 30 transaction objects
		for (int i = 1; i <= 30; i++) {

			ProcessTransaction transaction = new ProcessTransaction("TXN" + i, "GW" + i, 1000.0 + i, "Region" + i);
			 transactions.add(transaction);
			 System.out.println(transaction.transactionId);
			 System.out.println(transaction.transactionId.hashCode());

		}
		
		System.out.println(transactions.size());

	}

}
