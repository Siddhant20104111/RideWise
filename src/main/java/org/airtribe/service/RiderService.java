package org.airtribe.service;

import org.airtribe.model.Rider;
import org.airtribe.repository.RiderRepository;

public class RiderService {

    private final RiderRepository riderRepository;

    public RiderService(RiderRepository riderRepository) {
        this.riderRepository = riderRepository;
    }

    public void registerRider(Rider rider) {
        riderRepository.save(rider);
    }

    public Rider getRider(int id) {
        return riderRepository.findById(id);
    }
}
