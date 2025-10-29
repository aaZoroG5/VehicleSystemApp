package com.pluralsight;

public class Vehicle {

    //make protected properties so they extend to child classes
    protected String color;
    protected int numberOfPassangers;
    protected int cargoCapacity;
    protected int fuelCapacity;
    protected int crashAccidents;
    protected String soundSystem;
    protected String sleeperCab;
    protected int maxHeight;

    //generate vehicle constructor
    public Vehicle(String color, int numberOfPassangers, int cargoCapacity, int fuelCapacity) {
        this.color = color;
        this.numberOfPassangers = numberOfPassangers;
        this.cargoCapacity = cargoCapacity;
        this.fuelCapacity = fuelCapacity;
    }

    //default constructor
    public Vehicle() {
    }

    //getters and setters on ALL vehicles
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

    //generate getters/setters for the unique vehicle properties
    public int getCrashAccidents() {
        return crashAccidents;
    }

    public void setCrashAccidents(int crashAccidents) {
        this.crashAccidents = crashAccidents;
    }

    public String getSoundSystem() {
        return soundSystem;
    }

    public void setSoundSystem(String soundSystem) {
        this.soundSystem = soundSystem;
    }

    public String getSleeperCab() {
        return sleeperCab;
    }

    public void setSleeperCab(String sleeperCab) {
        this.sleeperCab = sleeperCab;
    }

    public int getMaxHeight() {
        return maxHeight;
    }

    public void setMaxHeight(int maxHeight) {
        this.maxHeight = maxHeight;
    }
}
