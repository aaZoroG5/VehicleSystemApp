package com.pluralsight;

public class Moped extends Vehicle{

    public Moped(String color, int numberOfPassangers, int cargoCapacity, int fuelCapacity, int crashes) {
        super(color,numberOfPassangers,cargoCapacity,fuelCapacity);
        this.crashAccidents = crashes;
    }

}
