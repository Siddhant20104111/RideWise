package org.airtribe.strategy;

import org.airtribe.model.Ride;

public interface FareStrategy {
    double calculateFare(Ride ride);
}
