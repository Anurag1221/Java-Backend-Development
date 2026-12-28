package com.kodewala.map;

//TreeMap
import java.util.Map;
import java.util.TreeMap;

class Car implements Comparable<Car>{

	String carName;
	String model;

	public Car(String carName, String model) {
		super();
		this.carName = carName;
		this.model = model;
	}

	@Override
	public int compareTo(Car c) {

		return this.carName.compareTo(c.carName);
	}

}

public class Driver {

	public static void main(String[] args) {

		Car c1 = new Car("Swift", "VXI");
		Car c2 = new Car("Creta", "SX");
		Car c3 = new Car("Nexon", "XZ Plus");
		Car c4 = new Car("City", "ZX");
		Car c5 = new Car("Thar", "LX");

		Map<String, String> map = new TreeMap<String, String>();
		map.put(c1.carName, c1.model);
		map.put(c2.carName, c2.model);
		map.put(c3.carName, c3.model);
		map.put(c4.carName, c4.model);
		map.put(c5.carName, c5.model);

		for (Map.Entry<String, String> entry : map.entrySet()) {
			System.out.println(entry.getKey() + " : " + entry.getValue());
		}
	}

}
