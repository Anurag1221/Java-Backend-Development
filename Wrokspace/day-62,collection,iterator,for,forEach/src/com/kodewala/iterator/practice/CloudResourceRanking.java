package com.kodewala.iterator.practice;

import java.util.ArrayList;
import java.util.Comparator;

class CloudResource implements Comparable<CloudResource> {

	String serverId;
	String region;
	double cpuUtilization;
	double memoryUtilization;

	public CloudResource(String serverId, String region, double cpuUtilization, double memoryUtilization) {
		super();
		this.serverId = serverId;
		this.region = region;
		this.cpuUtilization = cpuUtilization;
		this.memoryUtilization = memoryUtilization;
	}

	@Override
	public int compare(CloudResource o1, CloudResource o2) {
		int cpuResult = Double.compare(o2.cpuUtilization, o1.cpuUtilization);
		return 0;
	}

}

//class CpuUtilizationComparator implements Comparable<CloudResource> {
//
//	@Override
//	public int compareTo(CloudResource o1, CloudResource o2) {
//
//		int result = Double.compare(o2.cpuUtilization, o1.cpuUtilization);
//		return 0;
//	}
//
//}

public class CloudResourceRanking {

	public static void main(String[] args) {
		ArrayList<CloudResource> resources = new ArrayList<>();

		resources.add(new CloudResource("AWS-101", "Mumbai", 45.5, 60.2));
		resources.add(new CloudResource("AWS-102", "Bangalore", 78.3, 72.5));
		resources.add(new CloudResource("AWS-103", "Singapore", 35.6, 40.8));
		resources.add(new CloudResource("AWS-104", "Mumbai", 89.2, 85.4));
		resources.add(new CloudResource("AWS-105", "Hyderabad", 55.7, 62.1));
		resources.add(new CloudResource("AWS-106", "London", 92.5, 90.3));
		resources.add(new CloudResource("AWS-107", "Bangalore", 25.4, 35.6));
		resources.add(new CloudResource("AWS-108", "Singapore", 67.8, 70.2));
		resources.add(new CloudResource("AWS-109", "London", 48.9, 52.3));
		resources.add(new CloudResource("AWS-110", "Hyderabad", 81.6, 78.4));
	}

}
