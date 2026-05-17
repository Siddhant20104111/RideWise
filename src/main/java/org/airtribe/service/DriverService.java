package org.airtribe.service;

import org.airtribe.model.Driver;
import org.airtribe.repository.DriverRepository;

import java.util.List;
import java.util.stream.Collectors;

public class DriverService {

    private final DriverRepository driverRepository;

    public DriverService(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }

    public void registerDriver(Driver driver) {
        driverRepository.save(driver);
    }

    public List<Driver> getAvailableDrivers() {

        return driverRepository.findAll()
                .stream()
                .filter(Driver::isAvailable)
                .collect(Collectors.toList());
    }

    public Driver getDriver(int id) {
        return driverRepository.findById(id);
    }
}
