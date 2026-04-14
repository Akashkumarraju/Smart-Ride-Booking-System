package com.Srbs.model;

public class MiniRide extends Ride {

	public MiniRide(int rideId, double distance, double baseFare) {
		super(rideId, distance, baseFare);
	}

	@Override
	public double calculateFare() {
		// TODO Auto-generated method stub
		return getBaseFare() + (getDistance() * 10);
	}
	

}
