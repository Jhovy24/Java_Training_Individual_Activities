package com.bpi.m2Act6;

public class M2_Activity6Main {

	 public static void main(String[] args) {
	        // Create Car and Truck
	        Car myCar = new Car(4, "Honda");
	        Truck myTruck = new Truck(6, "Volvo");

	        // Call Car inherited/implemented methods
	        myCar.showInfo();
	        myCar.startEngine();
	        myCar.refuel();

	      // Call Truck inherited/implemented methods
	        myTruck.showInfo();
	        myTruck.startEngine();
	        myTruck.refuel();

	        // Destroy vehicles using destroyVehicle method
	        destroyVehicle(myCar);
	        destroyVehicle(myTruck);
	    }

	    // Method to destroy a vehicle
	    public static void destroyVehicle(Vehicle vehicle) {
	        vehicle.destroy();
	    }

}
