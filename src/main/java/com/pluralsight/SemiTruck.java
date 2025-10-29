package com.pluralsight;

public class SemiTruck extends Vehicle{

    //create an empty constructor
    public SemiTruck(){
        super();
    }
    //unique semitruck constructor that calls the parent class Vehicle using the super keyword
    public SemiTruck(String color, int numberOfPassangers, int cargoCapacity, int fuelCapacity, String sleeperCab) {
        super(color,numberOfPassangers,cargoCapacity,fuelCapacity);
        this.sleeperCab = sleeperCab;
    }
}
