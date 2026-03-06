package com.example.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Entity.Ride;

import java.util.List;

public interface RideRepositry extends JpaRepository<Ride, Integer> {
	// Fix: Old method returned a single Ride — a user can have multiple rides.
	List<Ride> findAllByUserId(int userId);
}
