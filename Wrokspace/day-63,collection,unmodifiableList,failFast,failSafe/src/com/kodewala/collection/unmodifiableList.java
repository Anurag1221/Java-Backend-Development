package com.kodewala.collection;
//unmodifiableList list
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class unmodifiableList {

	public static void main(String[] args) {
		// 1st
		List<String> list = new ArrayList<String>();
		list.add("Dehli");
		list.add("Bangalore");

		// 2nd
		List<String> list1 = Arrays.asList("BLR", "DL", "AHM");
		// trying ti modify it
		list1.set(2, "Mysore");

		System.out.println(list1);
		
		//to protect list for modification we make list as a unmodifiableList list
		List<String> unmodifiableList = Collections.unmodifiableList(list);
		unmodifiableList.set(0, "something");

	}

}
