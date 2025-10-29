package com.pluralsight;

public class Moped extends Vehicle{

    //empty constructor
    public Moped(){
        super();
    }
    //unique moped constructor that calls the parent class Vehicle using the super keyword
    public Moped(String color, int numberOfPassangers, int cargoCapacity, int fuelCapacity, int crashes) {
        super(color,numberOfPassangers,cargoCapacity,fuelCapacity);
        this.crashAccidents = crashes;
   }

}
