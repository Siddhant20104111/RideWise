package org.airtribe.repository;

import org.airtribe.model.Rider;

import java.util.HashMap;
import java.util.Map;

public class RiderRepository {

    private final Map<Integer, Rider> riders = new HashMap<>();

    public void save(Rider rider) {
        riders.put(rider.getId(), rider);
    }

    public Rider findById(int id) {
        return riders.get(id);
    }
}
