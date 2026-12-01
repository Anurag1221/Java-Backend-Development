package com.kodewala.practice;

import java.util.LinkedList;

public class NetworkOutageTracker {

	public static void main(String[] args) {
		
		 // 1. Create a LinkedList of tower IDs
		LinkedList<String> towerIds = new LinkedList<>();

		// 2. Add 5 tower IDs
        towerIds.add("TOWER101");
        towerIds.add("TOWER102");
        towerIds.add("TOWER103");
        towerIds.add("TOWER104");
        towerIds.add("TOWER105");
        
        // 3. Add a new tower ID at the beginning
        towerIds.add(0, "TOWER100");
        // 4. Add another tower ID at the end
        towerIds.add(towerIds.size(), "TOWER106");
        
        // 5. Display all tower IDs
        System.out.println(towerIds);
        
     // 6. Display first and last tower IDs
        System.out.println(towerIds.get(0));
        System.out.println(towerIds.get(towerIds.size()-1));

	}

}
