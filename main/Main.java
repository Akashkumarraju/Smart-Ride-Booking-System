package com.Srbs.main;

import com.Srbs.model.MiniRide;
import com.Srbs.model.PoolRide;
import com.Srbs.model.PrimeRide;
import com.Srbs.model.Ride;
import com.Srbs.service.RideService;

public class Main {
	public static void main(String args[])
	 {

        // Polymorphism
        Ride[] rides = new Ride[3];

        rides[0] = new MiniRide(1, 10, 50);
        rides[1] = new PrimeRide(2, 10, 75);
        rides[2] = new PoolRide(3, 8, 40);

        // Display Individual Rides
        for (Ride r : rides) {
            r.displayRideDetails();
        }

        // Service Class
        RideService service = new RideService();

        // Total Revenue
        double total = service.calculateTotalRevenue(rides);
        System.out.println("\nTotal Revenue: " + total);

        // Highest Fare Ride
        Ride highest = service.findHighestFareRide(rides);
        System.out.println("\nHighest Fare Ride:");
        highest.displayRideDetails();
    }
}


