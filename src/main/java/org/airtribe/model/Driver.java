package org.airtribe.model;

public class Driver {

    private int id;
    private String name;
    private double currentLocation;
    private boolean available;
    private int totalRides;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getCurrentLocation() {
        return currentLocation;
    }

    public void setCurrentLocation(double currentLocation) {
        this.currentLocation = currentLocation;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public int getTotalRides() {
        return totalRides;
    }

    public void setTotalRides(int totalRides) {
        this.totalRides = totalRides;
    }

    public void incrementRides() {
        totalRides++;
    }
    public Driver(int id, String name, double currentLocation) {
        this.id = id;
        this.name = name;
        this.currentLocation = currentLocation;
        this.available = true; // Drivers are available by default
        this.totalRides = 0; // Initialize total rides to 0
    }

    @Override
    public String toString() {
        return "Driver{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", location=" + currentLocation +
                ", available=" + available +
                ", totalRides=" + totalRides +
                '}';
    }
}
