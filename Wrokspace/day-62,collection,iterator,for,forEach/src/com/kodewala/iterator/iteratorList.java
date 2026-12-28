package com.kodewala.iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class iteratorList {

	public static void main(String[] args) {
		List<String> products = new ArrayList<String>();
		products.add("IPhone18");
		products.add("IPhone19");
		products.add("IPhone17");
		products.add("IPhone10");

		// for loop
		for (int i = 0; i < products.size(); i++) {
			System.out.println(products.get(i));
		}
		
		System.out.println();
		
		// for loop
		for (String s: products) {
			System.out.println(s);
		}
		
		System.out.println();
		
		//Using iterator
		Iterator<String> itr = products.iterator();
		
		while(itr.hasNext()) { //check if next element is available -- check the element in forward direction
			
			String product = itr.next(); // getting the element
			System.out.println(product);
		}

	}

}
