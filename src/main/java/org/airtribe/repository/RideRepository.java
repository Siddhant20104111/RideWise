package org.airtribe.repository;

import org.airtribe.model.Ride;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RideRepository {

    private final Map<Integer, Ride> rides = new HashMap<>();

    public void save(Ride ride) {
        rides.put(ride.getId(), ride);
    }

    public Ride findById(int id) {
        return rides.get(id);
    }

    public List<Ride> findAll() {
        return new ArrayList<>(rides.values());
    }
}
