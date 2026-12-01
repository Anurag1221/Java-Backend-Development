package com.kodewala.linkedlist;

import java.util.LinkedList;

public class AddElementMiddle {

	public static void main(String[] args) {

		// Creating linkedlist which can store an element
		LinkedList<String> list = new LinkedList<String>();

		// Storing elements
		list.add("BLR");
		list.add("CH");
		list.add("HYD");
		list.add("MYSORE");
		list.add("DL");
		list.add("CG");
		list.add("AHM");
		list.add("RAIPUR");

		list.add(3, "Nagpur");
		
		System.out.println(list);
	}

}
