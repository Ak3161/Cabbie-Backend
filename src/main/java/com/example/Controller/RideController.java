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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Entity.Ride;
import com.example.Service.RideService;

@RestController
@RequestMapping("/api/rides")
public class RideController {

	private final RideService rideService;

	public RideController(RideService rideService) {
		this.rideService = rideService;
	}

	// Request a Ride
	@PostMapping("/request")
	public ResponseEntity<Ride> requestRide(@RequestBody Ride ride) {
		Ride saved = rideService.saveRide(ride);
		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	}

	// View Ride Details by Ride ID
	@GetMapping("/{rideId}")
	public ResponseEntity<Ride> getRideById(@PathVariable int rideId) {
		Ride ride = rideService.getRideByRideId(rideId);
		if (ride == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(ride);
	}

	// View All Rides
	@GetMapping
	public ResponseEntity<List<Ride>> getAllRides() {
		return ResponseEntity.ok(rideService.getAllRides());
	}

	// View Ride History for a specific User
	@GetMapping("/user/{userId}")
	public ResponseEntity<List<Ride>> getRidesByUserId(@PathVariable int userId) {
		List<Ride> rides = rideService.getRidesByUserId(userId);
		return ResponseEntity.ok(rides);
	}

	// Update Ride Status (e.g., ACCEPTED, IN_PROGRESS, COMPLETED, CANCELLED)
	@PutMapping("/{rideId}/status")
	public ResponseEntity<Ride> updateRideStatus(@PathVariable int rideId, @RequestParam String status) {
		Ride updated = rideService.updateRideStatus(rideId, status);
		if (updated == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(updated);
	}

	// Cancel a Ride (sets status to CANCELLED - NOT a hard delete)
	@PutMapping("/{rideId}/cancel")
	public ResponseEntity<Ride> cancelRide(@PathVariable int rideId) {
		Ride cancelled = rideService.updateRideStatus(rideId, "CANCELLED");
		if (cancelled == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(cancelled);
	}

	// Assign a Driver to a Ride
	@PutMapping("/{rideId}/assign-driver/{driverId}")
	public ResponseEntity<Ride> assignDriver(@PathVariable int rideId, @PathVariable int driverId) {
		Ride updated = rideService.assignDriver(rideId, driverId);
		if (updated == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(updated);
	}

	// Hard delete a ride record (admin use)
	@DeleteMapping("/{rideId}")
	public ResponseEntity<String> removeRide(@PathVariable int rideId) {
		try {
			rideService.deleteRideById(rideId);
			return ResponseEntity.ok("Ride Deleted Successfully");
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		}
	}
}
