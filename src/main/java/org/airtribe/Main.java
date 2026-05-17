package org.airtribe;

import org.airtribe.exception.NoDriverAvailableException;
import org.airtribe.model.Driver;
import org.airtribe.model.Rider;
import org.airtribe.repository.DriverRepository;
import org.airtribe.repository.RideRepository;
import org.airtribe.repository.RiderRepository;
import org.airtribe.service.DriverService;
import org.airtribe.service.RideService;
import org.airtribe.service.RiderService;
import org.airtribe.strategy.DefaultFareStrategy;
import org.airtribe.strategy.FareStrategy;
import org.airtribe.strategy.NearestDriverStrategy;
import org.airtribe.strategy.RideMatchingStrategy;
import org.airtribe.util.IdGenerator;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        RiderRepository riderRepository = new RiderRepository();
        DriverRepository driverRepository = new DriverRepository();
        RideRepository rideRepository = new RideRepository();

        RiderService riderService =
                new RiderService(riderRepository);

        DriverService driverService =
                new DriverService(driverRepository);

        RideMatchingStrategy matchingStrategy =
                new NearestDriverStrategy();

        FareStrategy fareStrategy =
                new DefaultFareStrategy();

        RideService rideService =
                new RideService(
                        rideRepository,
                        driverService,
                        matchingStrategy,
                        fareStrategy
                );

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== RideWise Menu =====");
            System.out.println("1. Add Rider");
            System.out.println("2. Add Driver");
            System.out.println("3. View Available Drivers");
            System.out.println("4. Request Ride");
            System.out.println("5. Complete Ride");
            System.out.println("6. View Rides");
            System.out.println("7. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Rider ID: ");
                    int riderId =
                            IdGenerator.generateRiderId();

                    System.out.print("Name: ");
                    String riderName = sc.next();

                    System.out.print("Location: ");
                    double riderLocation = sc.nextDouble();

                    riderService.registerRider(
                            new Rider(
                                    riderId,
                                    riderName,
                                    riderLocation
                            )
                    );

                    break;

                case 2:
                    System.out.print("Driver ID: ");
                    int driverId = IdGenerator.generateDriverId();

                    System.out.print("Name: ");
                    String driverName = sc.next();

                    System.out.print("Location: ");
                    double driverLocation = sc.nextDouble();

                    driverService.registerDriver(
                            new Driver(
                                    driverId,
                                    driverName,
                                    driverLocation
                            )
                    );

                    break;

                case 3:
                    driverService.getAvailableDrivers()
                            .forEach(System.out::println);
                    break;

                case 4:

                    System.out.print("Ride ID: ");
                    int rideId = IdGenerator.generateRideId();

                    System.out.print("Rider ID: ");
                    int rId = IdGenerator.generateRiderId();


                    Rider rider = riderService.getRider(rId);

                    if (rider == null) {
                        System.out.println("Rider not found");
                        break;
                    }

                    System.out.print("Distance: ");
                    double distance = sc.nextDouble();

                    try {

                        rideService.requestRide(
                                rideId,
                                rider,
                                distance
                        );

                    } catch (NoDriverAvailableException e) {

                        System.out.println(e.getMessage());
                    }

                    break;

                case 5:

                    System.out.print("Ride ID: ");
                    int completeRideId = sc.nextInt();

                    rideService.completeRide(completeRideId);

                    break;

                case 6:

                    rideService.getAllRides()
                            .forEach(System.out::println);

                    break;

                case 7:
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}