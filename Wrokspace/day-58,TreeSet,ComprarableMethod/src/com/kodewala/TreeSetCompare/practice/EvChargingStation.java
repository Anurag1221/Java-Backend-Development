package com.kodewala.TreeSetCompare.practice;

import java.util.Set;
import java.util.TreeSet;

class Station implements Comparable<Station> {

	String stationId;
	String area;
	int waitMinutes;

	public Station(String stationId, String area, int waitMinutes) {
		this.stationId = stationId;
		this.area = area;
		this.waitMinutes = waitMinutes;
	}

	@Override
	public int compareTo(Station s) {

		int result = Integer.compare(this.waitMinutes, s.waitMinutes);
		if (result == 0) {

			return this.stationId.compareTo(s.stationId);
		}

		return result;

	}

	@Override
	public String toString() {

		return this.stationId + " " + this.area + " " + this.waitMinutes;
	}

}

public class EvChargingStation {

	public static void main(String[] args) {
		Station s1 = new Station("CH-04", "Whitefield", 25);
		Station s2 = new Station("CH-01", "Hebbal", 10);
		Station s3 = new Station("CH-03", "Indiranagar", 25);
		Station s4 = new Station("CH-02", "HSR", 5);

		Set<Station> set = new TreeSet<Station>();
		set.add(s1);
		set.add(s2);
		set.add(s3);
		set.add(s4);

		for (Station s : set) {
			System.out.println(s);
		}

	}

}
