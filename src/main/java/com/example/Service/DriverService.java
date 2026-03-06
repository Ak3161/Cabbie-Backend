package com.example.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.Entity.Driver;
import com.example.Repository.DriverRepository;

@Service
public class DriverService {

	private final DriverRepository driverRepository;

	public DriverService(DriverRepository driverRepository) {
		this.driverRepository = driverRepository;
	}

	public Driver saveDriver(Driver driver) {
		return driverRepository.save(driver);
	}

	public Driver getDriverById(int id) {
		return driverRepository.findById(id).orElse(null);
	}

	public List<Driver> getAllDrivers() {
		return driverRepository.findAll();
	}

	public Driver getDriverByVehicleNumber(String vehicleNumber) {
		return driverRepository.findByVehicleNumber(vehicleNumber);
	}

	/**
	 * Fix: Old controller looped in-memory and had save() commented out.
	 * Now properly fetches from DB, updates each field, and persists.
	 */
	public Driver updateDriver(int id, Driver updatedDriver) {
		Optional<Driver> optional = driverRepository.findById(id);
		if (optional.isEmpty()) {
			return null;
		}
		Driver existing = optional.get();
		existing.setDriverName(updatedDriver.getDriverName());
		existing.setDriverPhone(updatedDriver.getDriverPhone());
		existing.setVehicleNumber(updatedDriver.getVehicleNumber());
		return driverRepository.save(existing);
	}

	public boolean deleteDriverById(int id) {
		if (!driverRepository.existsById(id)) {
			return false;
		}
		driverRepository.deleteById(id);
		return true;
	}
}
