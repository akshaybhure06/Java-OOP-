package com.akshay.lab.elc;

import com.akshay.lab.blc.Car1;
import com.akshay.lab.blc.Engine;
public class TestCar {

	public static void main(String[] args) {
		Engine engine = new Engine("V6 Hybrid", 3000);
		Car1 car = new Car1("Toyota", "Camry", 2023, engine);
		System.out.println(car);
		}

}
