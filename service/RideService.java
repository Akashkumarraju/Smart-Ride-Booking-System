package com.Srbs.service;

import com.Srbs.model.Ride;

public class RideService {
	   // Total Revenue
    public double calculateTotalRevenue(Ride[] rides) {
        double total = 0;
        for (Ride r : rides) {
            total += r.calculateFare();
        }
        return total;
    }

    // Highest Fare Ride
    public Ride findHighestFareRide(Ride[] rides) {
        Ride highest = rides[0];

        for (Ride r : rides) {
            if (r.calculateFare() > highest.calculateFare()) {
                highest = r;
            }
        }
        return highest;
    }

//	public double calculateTotalRevenue1(Ride[] rides) {
//		// TODO Auto-generated method stub
//		return 0;
//	}

}
