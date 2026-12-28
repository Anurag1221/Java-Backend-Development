package com.kodewala.map.practice;

import java.util.Map.Entry;
import java.util.TreeMap;

public class MarketPriceRegistry {

	public static void main(String[] args) {
		TreeMap<String, Double> stocks = new TreeMap<String, Double>();
		stocks.put("AAPL", 195.50);
		stocks.put("MSFT", 420.75);
		stocks.put("GOOGL", 175.20);
		stocks.put("AMZN", 185.30);
		stocks.put("TSLA", 245.60);
		stocks.put("NVDA", 130.45);
		stocks.put("META", 510.80);
		stocks.put("NFLX", 650.25);

		for (Entry<String, Double> entry : stocks.entrySet()) {
			System.out.println(entry.getKey() + " " + entry.getValue());
		}

		System.out.println();
		System.out.println(stocks.firstKey());
		System.out.println(stocks.lastKey());
		System.out.println(stocks.lowerKey("TSLA"));
		stocks.remove("GOOGL", 175.20);

		System.out.println();
		for (Entry<String, Double> entry : stocks.entrySet()) {
			System.out.println(entry.getKey() + " " + entry.getValue());
		}

	}

}
