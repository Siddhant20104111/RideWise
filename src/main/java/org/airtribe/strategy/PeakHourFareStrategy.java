package org.airtribe.strategy;

import org.airtribe.model.Ride;

public class PeakHourFareStrategy implements FareStrategy {

    @Override
    public double calculateFare(Ride ride) {

        double normalFare = 50 + (ride.getDistance() * 12);

        return normalFare * 1.5;
    }
}
