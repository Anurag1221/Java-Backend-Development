package com.kodewala.set.hashset53;

class person{
	
}


public class Driver1 {	

	public static void main(String[] args) {
		
		String city1 = "Chennai"; // --> apply some formula in 9th index
		String city2 = "Chennai";
		
		int hash1 = city1.hashCode();
		int hash2 = city2.hashCode();
		
		System.out.println(hash1);
		System.out.println(hash2);
		
		person p1 = new person();
		person p2 = new person();
		
		System.out.println(p1.hashCode());
		System.out.println(p2.hashCode());
		
		

	}

}
