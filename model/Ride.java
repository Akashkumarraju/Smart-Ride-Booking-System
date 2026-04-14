package com.Srbs.model;

public abstract class Ride {
	private int rideId;
	private double distance;
	private double baseFare;
	public Ride(int rideId, double distance, double baseFare) {
		this.rideId = rideId;
		this.distance = distance;
		this.baseFare = baseFare;
	}
	public abstract double calculateFare();
    
    public void displayRideDetails() {
 	   System.out.println("Ride Id:"+rideId + "Fare:"+calculateFare());
    }
    public int getRideId() {
        return rideId;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        if (distance > 0) {
            this.distance = distance;
        } else {
            System.out.println("Invalid distance! Setting default to 1");
            this.distance = 1;
        }
    }

    public double getBaseFare() {
        return baseFare;
    }

    public void setBaseFare(double baseFare) {
        if (baseFare >= 0) {
            this.baseFare = baseFare;
        } else {
            System.out.println("Invalid base fare! Setting default to 0");
            this.baseFare = 0;
        }
    }
    
	
	       

}
