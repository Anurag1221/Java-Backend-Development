package com.kodewala.TreeHashSet.practice;

import java.rmi.server.RemoteServer;
import java.util.Set;
import java.util.TreeSet;

class Node implements Comparable<Node> {
	String serverId;
	String serverName;
	int priorityLevel;

	public Node(String serverId, String serverName, int priorityLevel) {
		super();
		this.serverId = serverId;
		this.serverName = serverName;
		this.priorityLevel = priorityLevel;
	}

	@Override
	public int compareTo(Node n) {
		return Integer.compare(this.priorityLevel, n.priorityLevel);
	}

	@Override
	public String toString() {
		return serverId + " " + serverName + " " + priorityLevel;
	}
}

public class CloudServerNode {

	public static void main(String[] args) {
		Set<Node> servers = new TreeSet<Node>();

		servers.add(new Node("SRV106", "Bangalore", 8080));
		servers.add(new Node("SRV102", "Mumbai", 8081));
		servers.add(new Node("SRV105", "Pune", 8082));
		servers.add(new Node("SRV101", "Chennai", 8083));
		servers.add(new Node("SRV104", "Hyderabad", 8084));
		servers.add(new Node("SRV103", "Delhi", 8085));

		for (Node n : servers) {
			System.out.println(n);
		}
	}
}
