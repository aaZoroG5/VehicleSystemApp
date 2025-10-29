package com.pluralsight;

public class Car extends Vehicle{

    //empty constructor
    public Car(){
        super();
    }
    //unique car constructor that calls the parent class Vehicle using the super keyword
    public Car(String color, int numberOfPassangers, int cargoCapacity, int fuelCapacity, String soundSystem) {
        super(color,numberOfPassangers,cargoCapacity,fuelCapacity);
        this.soundSystem = soundSystem;
    }

}
