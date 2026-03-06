package com.example.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.Entity.Driver;
import com.example.Entity.Ride;
import com.example.Repository.DriverRepository;
import com.example.Repository.RideRepositry;

import jakarta.transaction.Transactional;

@Service
public class RideService {

    private final RideRepositry rideRepository;
    private final DriverRepository driverRepository;

    public RideService(RideRepositry rideRepository, DriverRepository driverRepository) {
        this.rideRepository = rideRepository;
        this.driverRepository = driverRepository;
    }

    public Ride saveRide(Ride ride) {
        return rideRepository.save(ride);
    }

    public Ride getRideByRideId(int rideId) {
        return rideRepository.findById(rideId).orElse(null);
    }

    public List<Ride> getAllRides() {
        return rideRepository.findAll();
    }

    /**
     * Fix: Old method returned a single Ride for a userId.
     * A user can have MULTIPLE rides — must return List<Ride>.
     */
    public List<Ride> getRidesByUserId(int userId) {
        return rideRepository.findAllByUserId(userId);
    }

    public Ride updateRideStatus(int rideId, String status) {
        Optional<Ride> optional = rideRepository.findById(rideId);
        if (optional.isEmpty()) {
            return null;
        }
        Ride ride = optional.get();
        ride.setRideStatus(status);
        return rideRepository.save(ride);
    }

    public Ride assignDriver(int rideId, int driverId) {
        Optional<Ride> rideOptional = rideRepository.findById(rideId);
        Optional<Driver> driverOptional = driverRepository.findById(driverId);
        if (rideOptional.isEmpty() || driverOptional.isEmpty()) {
            return null;
        }
        Ride ride = rideOptional.get();
        ride.setDriver(driverOptional.get());
        ride.setRideStatus("ASSIGNED");
        return rideRepository.save(ride);
    }

    @Transactional
    public void deleteRideById(int rideId) {
        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new RuntimeException("Ride not found with id: " + rideId));
        rideRepository.delete(ride);
    }
}
