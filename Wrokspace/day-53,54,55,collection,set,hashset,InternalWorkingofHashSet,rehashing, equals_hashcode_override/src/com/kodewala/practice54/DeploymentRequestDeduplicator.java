package com.kodewala.practice54;

import java.util.HashSet;

public class DeploymentRequestDeduplicator {

	public static void main(String[] args) {
		// 1. Create HashSet of deployment request IDs
        HashSet<String> deploymentIds = new HashSet<>();

        // 2. Add 8 deployment requests (including 3 duplicates)

        deploymentIds.add("DEP101");
        deploymentIds.add("DEP102");
        deploymentIds.add("DEP103");
        deploymentIds.add("DEP104");
        deploymentIds.add("DEP105");

        deploymentIds.add("DEP101"); // Duplicate
        deploymentIds.add("DEP103"); // Duplicate
        deploymentIds.add("DEP105"); // Duplicate
        
        System.out.println("Total Unique Requests: " +deploymentIds.size());

	}

}
