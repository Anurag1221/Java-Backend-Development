package com.kodewala.hashmap.practice;

import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

public class StockPriceRankingEngine {

	public static void main(String[] args) {
		TreeMap<String, Double> map = new TreeMap<String, Double>();
		map.put("TCS", 3850.50);
		map.put("INFY", 1720.75);
		map.put("HDFCBANK", 1680.25);
		map.put("RELIANCE", 1250.80);
		map.put("WIPRO", 540.60);
		map.put("ICICIBANK", 1320.40);
		map.put("SBIN", 820.90);
		map.put("BHARTIARTL", 1890.50);
		map.put("ITC", 465.25);
		map.put("LT", 3580.75);

		// 4. Update price of an existing stock
		map.put("TCS", 3920.50);

		// iterator use to read collection data
		Iterator<Entry<String, Double>> itr = map.entrySet().iterator();

		while (itr.hasNext()) {

			Entry<String, Double> entry = itr.next();

			System.out.println(entry.getKey() + " " + entry.getValue());
		}

		// firstKey or lastKey
		System.out.println();
		System.out.println(map.firstKey());
		System.out.println(map.lastKey());

		// higherKey (print above key) or lowerKey (print below key)
		System.out.println();
		System.out.println(map.higherKey("INFY"));
		System.out.println(map.lowerKey("INFY"));

		// descendingMap
		System.out.println();
		System.out.println(map.descendingMap());
		// System.out.println(map.subMap(null, null));

		System.out.println(); // subMap --> use to print all key and values between (2 keys - starting or end
								// key)
		for (Map.Entry<String, Double> entry : map.subMap("HDFCBANK", true, "TCS", true).entrySet()) {

			System.out.println(entry.getKey() + " " + entry.getValue());
		}
	}

}
