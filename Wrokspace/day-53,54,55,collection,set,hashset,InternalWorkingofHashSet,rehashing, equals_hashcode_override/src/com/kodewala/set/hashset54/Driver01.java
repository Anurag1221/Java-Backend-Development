package com.kodewala.set.hashset54;

import java.util.HashSet;
import java.util.Set;

public class Driver01 {

	public static void main(String[] args) {
		
		Set<String> set = new HashSet<String>();
		set.add("BLR");
		set.add("Dehli");
		set.add("Mumbai");
		set.add("Hyd");
		set.add("Ahmedabad");
		set.add("Mysore");
		set.add("Ahmedabad");

		System.out.println(set);

	}

}

//created hashcode firstly
//"BLR".hachcode() = 663533;
//identify an index to store the element "BLR"
//use Bitwise And Operator :- index = hash & (capacity -1) , that give the index between capacity of hashset :- 0 to 7
//index 4th 
//ones identify the index, than created linked list with one node and element(BTR) will be store


