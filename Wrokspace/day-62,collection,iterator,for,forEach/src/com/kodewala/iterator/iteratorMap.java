package com.kodewala.iterator;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

public class iteratorMap {

	public static void main(String[] args) {
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("KA", "BLR");
		map.put("TN", "CH");
		map.put("RJ", "JP");
		
		//convert into map to set of entries(map --> set --> apply iterator)
		Set<Entry<String, String>> set = map.entrySet();
		
		Iterator<Entry<String, String>> itr = set.iterator();
		
		while(itr.hasNext()) {
			
			Entry<String, String> entry = itr.next();
			System.out.println(entry.getKey() +" "+ entry.getValue());
		}
		

	}

}
