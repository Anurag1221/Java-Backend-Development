package com.kodewala.set.hashset55;

import java.util.HashSet;
import java.util.Set;

public class Driver {

	public static void main(String[] args) {
		Set<String> list = new HashSet<String>();
		//default capacity = 16;
		//LoadFactor = 75% of defaultcapacity
		//ThreshHold capacity = 12
		
		//once you add more than 75% of an elements (TH > 12) double the capacity 32 
		list.add("BLR1"); // 1st
		list.add("BLR2");
		list.add("BLR3");
		list.add("BLR4");
		list.add("BLR5");
		list.add("BLR6");
		list.add("BLR7");
		list.add("BLR8");
		list.add("BLR9");
		list.add("BLR10");
		list.add("BLR11");
		list.add("BLR12"); // 12th element
		System.out.println(list);
		list.add("BLR13"); // 1t3h element

	}

}
