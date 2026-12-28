package com.kodewala.hashmap;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Driver {

	public static void main(String[] args) {
		Set<String> set = new HashSet<String>();
		set.add("xyz"); // HashSet internally use HashMap--> key =xyz, value ? --> dummy value 
		System.out.println(set);
		
		//Storing Key(Key will be unique) and Value(Can be duplicate) 
		Map<String, String> map = new HashMap<String, String>();  //Default capacity --> 16
		
		map.put("KA", "BLR");
		map.put("TN", "CH");
		map.put("TS", "HYD");
		map.put("AP", "VPT");
		map.put("GJ", "Gandhinager1");
		map.put("GJ", "Gandhinager2");
		map.put("PB", "CG");
		map.put("HR", "CG");
		
		System.out.println(map);
		

	}

}
