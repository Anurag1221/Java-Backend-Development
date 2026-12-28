package com.kodewala.TreeHashSet.practice;

import java.util.TreeSet;

class Snapshot implements Comparable<Snapshot> {
	String stockSymbol;
	double currentPrice;
	String exchangeName;

	public Snapshot(String stockSymbol, double currentPrice, String exchangeName) {
		super();
		this.stockSymbol = stockSymbol;
		this.currentPrice = currentPrice;
		this.exchangeName = exchangeName;
	}

	@Override
	public int compareTo(Snapshot s) {

		return Double.compare(this.currentPrice, s.currentPrice);
	}
	
	@Override
	public String toString() {
		
		return this.stockSymbol +" "+ this.currentPrice +" "+ this.exchangeName;
	}

}

public class MarketPriceSnapshot {

	public static void main(String[] args) {

		Snapshot s1 = new Snapshot("TCS", 3500.50, "NSE");
		Snapshot s2 = new Snapshot("INFY", 1850.25, "NSE");
		Snapshot s3 = new Snapshot("RELIANCE", 1450.75, "BSE");
		Snapshot s4 = new Snapshot("HDFC", 1700.00, "NSE");
		Snapshot s5 = new Snapshot("WIPRO", 550.50, "BSE");
		Snapshot s6 = new Snapshot("ICICI", 1250.25, "NSE");
		Snapshot s7 = new Snapshot("SBIN", 550.50, "NSE");
		
		TreeSet<Snapshot> tree = new TreeSet<Snapshot>();
		tree.add(s1);
		tree.add(s2);
		tree.add(s3);
		tree.add(s4);
		tree.add(s5);
		tree.add(s6);
		tree.add(s7);
		
		
		for(Snapshot s : tree) {
			System.out.println(s);
		}
		
		System.out.println(tree.size());
	}

}
