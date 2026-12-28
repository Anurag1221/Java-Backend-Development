package com.kodewala.collection;
//Fail Safe
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class FailSafe {

	public static void main(String[] args) {
		CopyOnWriteArrayList<String> arrayList = new CopyOnWriteArrayList<String>();
		arrayList.add("BLR");
		arrayList.add("DL");
		arrayList.add("AHM");
		arrayList.add("JP");

		Iterator<String> itr = arrayList.iterator();
		while (itr.hasNext()) {
			String element = itr.next();
			System.out.println(element);

			arrayList.add("mumbai");
		}
		System.out.println(arrayList);

	}

}
