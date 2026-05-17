package org.airtribe.repository;

import org.airtribe.model.Driver;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DriverRepository {

    private final Map<Integer, Driver> drivers = new HashMap<>();

    public void save(Driver driver) {
        drivers.put(driver.getId(), driver);
    }

    public List<Driver> findAll() {
        return new ArrayList<>(drivers.values());
    }

    public Driver findById(int id) {
        return drivers.get(id);
    }
}
