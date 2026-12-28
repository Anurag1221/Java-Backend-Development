package com.kodewala.TreeSetCompare.practice;

import java.net.MulticastSocket;
import java.util.NavigableSet;
import java.util.TreeMap;
import java.util.TreeSet;

class EnergyOffer implements Comparable<EnergyOffer> {

	final String sellerId;
	final double pricePerUnit;
	final int units;

	public EnergyOffer(String sellerId, double pricePerUnit, int units) {
		super();
		this.sellerId = sellerId;
		this.pricePerUnit = pricePerUnit;
		this.units = units;
	}

	@Override
	public int compareTo(EnergyOffer e) {

		int result = Double.compare(this.pricePerUnit, e.pricePerUnit);

		if (result == 0) {
			result = Integer.compare(e.units, this.units); // more units first
		}

		if (result == 0) {
			return this.sellerId.compareTo(e.sellerId);
		}
		return result;
	}

	public String toString() {

		return this.sellerId + " " + this.pricePerUnit + " " + this.units;
	}
}

public class SolarEnergyOffer {

	public static void main(String[] args) {
		TreeSet<EnergyOffer> offers = new TreeSet<EnergyOffer>();

		offers.add(new EnergyOffer("S1", 6.00, 20));
		offers.add(new EnergyOffer("S2", 5.50, 10));
		offers.add(new EnergyOffer("S3", 6.00, 50));
		offers.add(new EnergyOffer("S4", 7.25, 100));
		offers.add(new EnergyOffer("S5", 5.50, 40));

		double maxPrice = 6.00;
		int needed = 80;
		double total = 0;

		EnergyOffer limit = new EnergyOffer("", maxPrice, 0);
		NavigableSet<EnergyOffer> affordable = offers.headSet(limit, false);

		for (EnergyOffer o : affordable) {
			if (needed == 0) {
				break;
			}
			int bought = Math.min(needed, o.units);
			double cost = bought * o.pricePerUnit;

			System.out.println(o.sellerId + " : " + bought + " units = Rs " + cost);

			needed -= bought;
			total += cost;
		}

		System.out.println("Total bill = Rs " + total);

		if (needed > 0) {
			System.out.println("Units still needed: " + needed);
		}
	}

}
