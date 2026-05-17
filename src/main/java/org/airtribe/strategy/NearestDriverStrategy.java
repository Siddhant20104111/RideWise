package org.airtribe.strategy;

import org.airtribe.model.Driver;
import org.airtribe.model.Rider;

import java.util.List;

public class NearestDriverStrategy implements RideMatchingStrategy{

    @Override
    public Driver findDriver(Rider rider, List<Driver> drivers) {
        Driver nearestDriver = null;
        double minDistance = Double.MAX_VALUE;

        for (Driver driver : drivers) {

            if(!driver.isAvailable()) {
                continue; // Skip unavailable drivers
            }

            double distance = Math.abs(rider.getLocation() - driver.getCurrentLocation());

            if (distance < minDistance) {
                minDistance = distance;
                nearestDriver = driver;
            }
        }

        return nearestDriver;
    }


}
