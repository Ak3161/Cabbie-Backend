package com.example.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Entity.Driver;
import com.example.Service.DriverService;

@RestController
@RequestMapping("/api/drivers")
public class DriverController {

	private final DriverService driverService;

	public DriverController(DriverService driverService) {
		this.driverService = driverService;
	}

	// Register / Add Driver
	@PostMapping("/add")
	public ResponseEntity<Driver> addDriver(@RequestBody Driver driver) {
		Driver saved = driverService.saveDriver(driver);
		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	}

	// View Driver Profile by ID
	@GetMapping("/{id}")
	public ResponseEntity<Driver> getDriverById(@PathVariable int id) {
		Driver driver = driverService.getDriverById(id);
		if (driver == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(driver);
	}

	// View All Drivers
	@GetMapping
	public ResponseEntity<List<Driver>> getAllDrivers() {
		return ResponseEntity.ok(driverService.getAllDrivers());
	}

	// Update Driver / Vehicle Details
	@PutMapping("/{id}")
	public ResponseEntity<Driver> updateDriver(@PathVariable int id, @RequestBody Driver driver) {
		Driver updated = driverService.updateDriver(id, driver);
		if (updated == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(updated);
	}

	// Delete Driver
	@DeleteMapping("/{id}")
	public ResponseEntity<String> removeDriver(@PathVariable int id) {
		boolean deleted = driverService.deleteDriverById(id);
		if (!deleted) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Driver Not Found");
		}
		return ResponseEntity.ok("Driver Deleted Successfully");
	}
}
