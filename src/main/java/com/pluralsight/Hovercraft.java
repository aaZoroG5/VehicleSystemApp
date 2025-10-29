package com.pluralsight;

public class Hovercraft extends Vehicle{

    //create empty constructor
    public Hovercraft(){

    }

    public Hovercraft(String color, int numberOfPassangers, int cargoCapacity, int fuelCapacity, int maxHeight) {
        super(color,numberOfPassangers,cargoCapacity,fuelCapacity);
        this.maxHeight = maxHeight;
    }

}
