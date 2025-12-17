package com.bpi.m2Act6;

public class Truck extends Vehicle implements Refuelable {
    public Truck(int numberOfWheels, String brand) {
        super(numberOfWheels, brand);
    }
    @Override
    public void showInfo() {
   	  System.out.println("The brand of the truck is " + this.brand + " with  " + this.numberOfWheels + " wheels");
    }
    @Override
    public void startEngine() {
        System.out.println("Truck engine started.");
    }

    @Override
    public void refuel() {
        System.out.println("Refueling the truck with diesel...");
    }

}

