package com.kodewala.TreeSetCompare.practice;

import java.util.TreeMap;
import java.util.TreeSet;

class CreditOrder implements Comparable<CreditOrder> {

	String side;
	String orderId;
	int price;
	int quantity;
	long sequenceNo;

	public CreditOrder(String side, String orderId, int price, int quantity, long sequenceNo) {
		super();
		this.orderId = orderId;
		this.side = side;
		this.price = price;
		this.quantity = quantity;
		this.sequenceNo = sequenceNo;
	}

	@Override
	public int compareTo(CreditOrder o) {
		
		int result = Integer.compare(o.price, this.quantity);
		int result1 = Integer.compare(this.price, o.quantity);
		
		if (result == 0 || result1 == 0) {
            result = Long.compare(this.sequenceNo, o.sequenceNo);     // earlier first
        }
		return result;
	}

	@Override
	public String toString() {
		return this.orderId + " " + this.price + " " + this.quantity + " " + this.sequenceNo;
	}

}

public class CarbonCreditOrder {

	public static void main(String[] args) {
		TreeSet<CreditOrder> buy = new TreeSet<CreditOrder>();

		buy.add(new CreditOrder("BUY", "B1", 800, 70, 1));
		buy.add(new CreditOrder("BUY", "B2", 860, 120, 2));

		TreeSet<CreditOrder> sell = new TreeSet<CreditOrder>();
		buy.add(new CreditOrder("SELL", "S1", 850, 100, 1));
		buy.add(new CreditOrder("SELL", "S2", 820, 50, 2));
		buy.add(new CreditOrder("SELL", "S3", 790, 100, 3));
		
		for(CreditOrder b: buy) {
			System.out.println(b);
		}
		
		for(CreditOrder s: sell) {
			System.out.println(s);
		}

	}

}
