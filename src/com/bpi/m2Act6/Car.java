package com.bpi.m2Act6;

public class Car extends Vehicle implements Refuelable {

     
     public Car(int numberOfWheels, String brand) {
         super(numberOfWheels, brand);
     }
     @Override
     public void showInfo() {
    	  System.out.println("The brand of the car is " + this.brand + " with  " + this.numberOfWheels + " wheels");
     }

     @Override
     public void startEngine() {
         System.out.println("Car engine started.");
     }

     @Override
     public void refuel() {
         System.out.println("Refueling the car with gasoline...");
     }
 }


  