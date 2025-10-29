package com.pluralsight;

public class VehicleSystemApp {

    public static void main(String[] args) {

       //create a new instance of each vehicle
        Moped slowRide = new Moped();
        slowRide.setColor("Navy Blue");
        slowRide.setNumberOfPassangers(2);
        slowRide.setCargoCapacity(20);
        slowRide.setFuelCapacity(5);

        System.out.println(slowRide.getColor() + slowRide.getNumberOfPassangers() + slowRide.getCargoCapacity() + slowRide.getFuelCapacity());

        Car taxi = new Car();
        taxi.setColor("Yellow");
        taxi.setNumberOfPassangers(4);
        taxi.setCargoCapacity(40);
        taxi.setFuelCapacity(15);

        SemiTruck ramTruck = new SemiTruck();
        ramTruck.setColor("Black");
        ramTruck.setNumberOfPassangers(4);
        ramTruck.setCargoCapacity(80);
        ramTruck.setFuelCapacity(130);

        Hovercraft craft = new Hovercraft();
        craft.setColor("Red");
        craft.setNumberOfPassangers(2);
        craft.setCargoCapacity(20);
        craft.setFuelCapacity(20);

    }

}
