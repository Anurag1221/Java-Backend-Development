package com.kodewala.practice56;

import java.util.HashSet;
import java.util.Set;

class Payment {

	String transactionId;
	String merchantId;
	double amount;

	public Payment(String transactionId, String merchantId, double amount) {
		super();
		this.transactionId = transactionId;
		this.merchantId = merchantId;
		this.amount = amount;
	}

	@Override
	public boolean equals(Object obj) {

		Payment payment = (Payment) obj;
		return payment.transactionId.equals(this.transactionId) && payment.merchantId.equals(this.merchantId);
	}

	public int hashCode() {

		return this.transactionId.hashCode() + this.merchantId.hashCode();
	}

}

public class PaymentReference {

	public static void main(String[] args) {

		Payment pay = new Payment("TXN100", "UPI", 6000);
		Payment pay1 = new Payment("TXN101", "UPI", 5000);
		Payment pay2 = new Payment("TXN101", "UPI", 5000);
		Payment pay3 = new Payment("TXN102", "CARD", 2500);
		Payment pay4 = new Payment("TXN103", "NETBANKING", 7000);
		Payment pay5 = new Payment("TXN104", "UPI", 1500);

		Set<Payment> set = new HashSet<Payment>();
		set.add(pay);
		set.add(pay1);
		set.add(pay2);
		set.add(pay3);
		set.add(pay4);
		set.add(pay5);

		System.out.println(pay1.equals(pay2));
		System.out.println(pay1.hashCode() + " " + pay2.hashCode());
		System.out.println(set.size());

	}

}
