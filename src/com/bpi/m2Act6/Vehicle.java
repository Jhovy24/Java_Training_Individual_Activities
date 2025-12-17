package com.bpi.m2Act6;

public abstract class Vehicle {
	
	protected int numberOfWheels;
	protected String brand;
	
	 public Vehicle(int numberOfWheels, String brand) {
	        this.numberOfWheels = numberOfWheels;
	        this.brand = brand;
	  	}
	
	abstract void startEngine();
	
	public void showInfo() {
	}
		
	  public int numberOfWheels() {
		   return numberOfWheels;
	   }
	   
	   public void setnumberOfWheels(int numberOfWheels) {
		   this.numberOfWheels = numberOfWheels;
		}
	   
	   public String getBrand() {
		   return brand;
	   }
	   
	   public void setBrand(String brand) {
		   this.brand = brand;
		}
	   public void destroy() {
	        System.out.println(brand + " vehicle destroyed.");
	    }

}
	   
	 
	 



