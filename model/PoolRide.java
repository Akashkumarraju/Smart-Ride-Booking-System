package com.Srbs.model;

public class PoolRide extends Ride{

	public PoolRide(int rideId, double distance, double baseFare) {
		super(rideId, distance, baseFare);
		// TODO Auto-generated constructor stub
	}

	@Override
	public double calculateFare() {
		double fare = getBaseFare() + (getDistance() * 8);
        return fare - (fare * 0.20);
	}

}
