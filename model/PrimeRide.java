package com.Srbs.model;

public class PrimeRide extends Ride {

	public PrimeRide(int rideId, double distance, double baseFare) {
		super(rideId, distance, baseFare);
		// TODO Auto-generated constructor stub
	}

	@Override
	public double calculateFare() {
		// TODO Auto-generated method stub
		return getBaseFare() + (getDistance() * 15) + 50;
	}

}
