package com.kodewala.hashmap.practice;

import java.util.HashMap;
import java.util.Map;

class Directory {

	private final Map<String, String> handles = new HashMap<>();

	public boolean register(String upiId, String bank) {
		return handles.putIfAbsent(upiId, bank) == null;
	}

	public String findBank(String upiId) {
		return handles.getOrDefault(upiId, "Not registered");
	}

	public int totalHandles() {
		return handles.size();
	}

}

public class UpiHandleDirectory {

	public static void main(String[] args) {
		Directory directory = new Directory();

		System.out.println(directory.register("ravi@okaxis", "Axis"));   // true
		System.out.println(directory.register("meena@ybl", "Yes Bank")); // true
		System.out.println(directory.register("ravi@okaxis", "HDFC"));   // false (rejected)

		System.out.println(directory.findBank("ravi@okaxis"));  // Axis
		System.out.println(directory.totalHandles());           // 2
		System.out.println(directory.findBank("unknown@upi"));  // Not registered

	}

}
