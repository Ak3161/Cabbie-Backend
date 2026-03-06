package com.example.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Entity.Driver;

public interface DriverRepository extends JpaRepository<Driver, Integer> {
	// Fix: vehicleNumber is a String in the entity — was incorrectly typed as
	// Double in old service
	Driver findByVehicleNumber(String vehicleNumber);
}
