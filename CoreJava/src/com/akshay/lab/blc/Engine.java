package com.akshay.lab.blc;

public class Engine {
	private String model;
	private int engineCapacity;
	
	public Engine(String model, int engineCapacity) {
		if(engineCapacity<=0)
		    {
			System.err.println("Error Invalid Input");
			System.exit(0);
			}
		
		this.model = model;
		this.engineCapacity = engineCapacity;
	}

	public String getModel() {
		return model;
	}

	public int getEngineCapacity() {
		return engineCapacity;
	}
	
	@Override
	public String toString() {
		return "Engine [model=" + model + ", engineCapacity=" + engineCapacity + "]";
	}

}
