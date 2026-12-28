package com.kodewala.TreeSetCompare.practice;

//import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

class Payment implements Comparable<Payment> {

	private final String txnRefId;
	private final int amount;

	public Payment(String txnRefId, int amount) {
		super();
		this.txnRefId = txnRefId;
		this.amount = amount;
	}

	@Override
	public int compareTo(Payment p) {

		return this.txnRefId.compareTo(p.txnRefId);
	}

	@Override
	public String toString() {

		return this.txnRefId + " " + this.amount;

	}

}

public class UpiPaymentRetry {

	public static void main(String[] args) {
		Payment p1 = new Payment("T9002", 500);
		Payment p2 = new Payment("T9001", 1200);
		Payment p3 = new Payment("T9002", 500);

		Set<Payment> payments = new TreeSet<Payment>();
		payments.add(p1);
		payments.add(p2);
		payments.add(p3);
		
		
		for(Payment p: payments) {
			System.out.println(p);
		}

	}

}
