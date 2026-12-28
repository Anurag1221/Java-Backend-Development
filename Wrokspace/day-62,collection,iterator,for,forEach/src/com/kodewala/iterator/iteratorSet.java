package com.kodewala.iterator;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class iteratorSet {

	public static void main(String[] args) {
		Set<String> products = new HashSet<String>();
		products.add("IPhone18");
		products.add("IPhone19");
		products.add("IPhone17");
		products.add("IPhone10");

		// iterate - iterator
		Iterator<String> itr = products.iterator();

		while (itr.hasNext()) {
			System.out.println(itr.next());
		}

	}

}
