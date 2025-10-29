package com.pluralsight;

public class Vehicle {

    //make protected properties so they extend to child classes
    protected String color;
    protected int numberOfPassangers;
    protected int cargoCapacity;
    protected int fuelCapacity;
    protected int crashAccidents;

    //generate vehicle constructor
    public Vehicle(String color, int numberOfPassangers, int cargoCapacity, int fuelCapacity) {
        this.color = color;
        this.numberOfPassangers = numberOfPassangers;
        this.cargoCapacity = cargoCapacity;
        this.fuelCapacity = fuelCapacity;
    }

    //getters and setters
    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getNumberOfPassangers() {
        return numberOfPassangers;
    }

    public void setNumberOfPassangers(int numberOfPassangers) {
        this.numberOfPassangers = numberOfPassangers;
    }

    public int getFuelCapacity() {
        return fuelCapacity;
    }

    public void setFuelCapacity(int fuelCapacity) {
        this.fuelCapacity = fuelCapacity;
    }

    public int getCargoCapacity() {
        return cargoCapacity;
    }

    public void setCargoCapacity(int cargoCapacity) {
        this.cargoCapacity = cargoCapacity;
    }
}
