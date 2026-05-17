package org.airtribe.service;

import org.airtribe.exception.NoDriverAvailableException;
import org.airtribe.model.Driver;
import org.airtribe.model.Ride;
import org.airtribe.model.RideStatus;
import org.airtribe.model.Rider;
import org.airtribe.repository.RideRepository;
import org.airtribe.strategy.FareStrategy;
import org.airtribe.strategy.RideMatchingStrategy;

import java.util.List;

public class RideService {


    private final RideRepository rideRepository;
    private final DriverService driverService;
    private final RideMatchingStrategy matchingStrategy;
    private final FareStrategy fareStrategy;

    public RideService(
            RideRepository rideRepository,
            DriverService driverService,
            RideMatchingStrategy matchingStrategy,
            FareStrategy fareStrategy
    ) {
        this.rideRepository = rideRepository;
        this.driverService = driverService;
        this.matchingStrategy = matchingStrategy;
        this.fareStrategy = fareStrategy;
    }



    public Ride requestRide(int rideId,
                            Rider rider,
                            double distance) {

        Ride ride = new Ride(rideId, rider, distance);

        List<Driver> availableDrivers =
                driverService.getAvailableDrivers();

        Driver driver =
                matchingStrategy.findDriver(rider, availableDrivers);

        if (driver == null) {
            throw new NoDriverAvailableException(
                    "No drivers available"
            );
        }

        ride.setDriver(driver);
        ride.setStatus(RideStatus.ASSIGNED);

        driver.setAvailable(false);
        driver.incrementRides();

        rideRepository.save(ride);

        double fare = fareStrategy.calculateFare(ride);

        System.out.println("Ride Assigned Successfully");
        System.out.println("Fare: " + fare);

        return ride;
    }

    public void completeRide(int rideId) {

        Ride ride = rideRepository.findById(rideId);

        if (ride == null) {
            System.out.println("Ride not found");
            return;
        }

        ride.setStatus(RideStatus.COMPLETED);

        Driver driver = ride.getDriver();

        if (driver != null) {
            driver.setAvailable(true);
        }

        System.out.println("Ride Completed");
    }

    public List<Ride> getAllRides() {
        return rideRepository.findAll();
    }
}
