package com.pluralsight;

import java.io.CharArrayReader;

public class VehicleSystemApp {

    public static void main(String[] args) {

       //create a new instance of each vehicle using setters
        Moped slowRide = new Moped();
        slowRide.setColor("Red");
        slowRide.setNumberOfPassangers(1);
        slowRide.setCargoCapacity(20);
        slowRide.setFuelCapacity(5);
        slowRide.setCrashAccidents(2);

        Car taxi = new Car();
        taxi.setColor("Yellow");
        taxi.setNumberOfPassangers(4);
        taxi.setCargoCapacity(40);
        taxi.setFuelCapacity(15);
        taxi.setSoundSystem("Bose");

        SemiTruck volvoTruck = new SemiTruck();
        volvoTruck.setColor("Black");
        volvoTruck.setNumberOfPassangers(2);
        volvoTruck.setCargoCapacity(2000);
        volvoTruck.setFuelCapacity(500);
        volvoTruck.setSleeperCab("Twin Bed");

        Hovercraft craft = new Hovercraft();
        craft.setColor("Orange");
        craft.setNumberOfPassangers(2);
        craft.setCargoCapacity(20);
        craft.setFuelCapacity(20);
        craft.setMaxHeight(15);

        //format and print
        System.out.printf("Color: %s| Passenger Size: %d| Cargo Capacity: %d lbs| Fuel capacity: %d L| Accidents: %d \n",slowRide.getColor(), slowRide.getNumberOfPassangers(), slowRide.getCargoCapacity(), slowRide.getFuelCapacity(), slowRide.getCrashAccidents());
        System.out.printf("Color: %s| Passenger Size: %d| Cargo Capacity: %d lbs| Fuel capacity: %d L| Sound System: %s \n",taxi.getColor(), taxi.getNumberOfPassangers(), taxi.getCargoCapacity(), taxi.getFuelCapacity(), taxi.getSoundSystem());
        System.out.printf("Color: %s| Passenger Size: %d| Cargo Capacity: %d lbs| Fuel capacity: %d L| Bed Size: %s \n",volvoTruck.getColor(), volvoTruck.getNumberOfPassangers(), volvoTruck.getCargoCapacity(), volvoTruck.getFuelCapacity(), volvoTruck.getSleeperCab());
        System.out.printf("Color: %s| Passenger Size: %d| Cargo Capacity: %d lbs| Fuel capacity: %d L| Max Altitude: %d ft \n",craft.getColor(), craft.getNumberOfPassangers(), craft.getCargoCapacity(), craft.getFuelCapacity(), craft.getMaxHeight());
        System.out.println("------------------------------------------------------------------------------------------------");

        //create a new instance of each vehicle using constructors
        Moped fordhamMoped = new Moped("Navy Blue", 2, 20, 5, 4);
        Car audi = new Car("Black", 4, 20, 20, "JBL");
        SemiTruck peterbilt = new SemiTruck("Silver", 2, 2000, 500, "Twin Bed");
        Hovercraft craft2 = new Hovercraft("Purple", 2, 20, 20, 10);

        System.out.printf("Color: %s| Passenger Size: %d| Cargo Capacity: %d lbs| Fuel capacity: %d L| Accidents: %d \n",fordhamMoped.getColor(), fordhamMoped.getNumberOfPassangers(), fordhamMoped.getCargoCapacity(), fordhamMoped.getFuelCapacity(), fordhamMoped.getCrashAccidents());
        System.out.printf("Color: %s| Passenger Size: %d| Cargo Capacity: %d lbs| Fuel capacity: %d L| Sound System: %s \n",audi.getColor(), audi.getNumberOfPassangers(), audi.getCargoCapacity(), audi.getFuelCapacity(), audi.getSoundSystem());
        System.out.printf("Color: %s| Passenger Size: %d| Cargo Capacity: %d lbs| Fuel capacity: %d L| Bed Size: %s \n",peterbilt.getColor(), peterbilt.getNumberOfPassangers(), peterbilt.getCargoCapacity(), peterbilt.getFuelCapacity(), peterbilt.getSleeperCab());
        System.out.printf("Color: %s| Passenger Size: %d| Cargo Capacity: %d lbs| Fuel capacity: %d L| Max Altitude: %d ft \n",craft2.getColor(), craft2.getNumberOfPassangers(), craft2.getCargoCapacity(), craft2.getFuelCapacity(), craft2.getMaxHeight());

    }

}
