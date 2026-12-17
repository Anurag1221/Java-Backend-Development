package com.kodewala.set.hashset53;

import java.util.HashSet;

public class Driver {

	public static void main(String[] args) {
		
		String elment = "CH";
		int hash = elment.hashCode();
		System.out.println(hash);
		
		//bitwise  AND operator hash & (N-1) --> 65864 & 16 --> 0 to 15 - 4th
		
		int spreadHash = hash^(hash >>> 16);
		
		int index = spreadHash & 15; //till java 7
		System.out.println(index);
		
//		int index = hash & 15; //till java 7
//		System.out.println(index);
		
		//default capacity : 16 (index = 0 to 15)
		HashSet<String> set = new HashSet<String>();
		
		set.add("BLR");
		set.add("CH");
		set.add("DL");
		set.add("BLR");
		set.add("AHM");
		set.add("CG");
		System.out.println(set);

	}

}
