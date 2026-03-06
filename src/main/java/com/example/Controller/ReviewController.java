package com.example.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Entity.Review;
import com.example.Service.ReviewService;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

	private final ReviewService reviewService;

	public ReviewController(ReviewService reviewService) {
		this.reviewService = reviewService;
	}

	// Create a Review for a Driver
	@PostMapping
	public ResponseEntity<Review> addReview(@RequestBody Review review) {
		Review saved = reviewService.saveReview(review);
		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	}

	// View a specific Review by ID
	// BUG FIX: PathVariable name was "{reviewid}" (lowercase) but method param
	// was "reviewId" (camelCase) — Spring could not bind the value, causing 500
	// error.
	@GetMapping("/{reviewId}")
	public ResponseEntity<Review> getReviewById(@PathVariable int reviewId) {
		try {
			Review review = reviewService.getReviewById(reviewId);
			return ResponseEntity.ok(review);
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
	}

	// View All Reviews
	@GetMapping
	public ResponseEntity<List<Review>> getAllReviews() {
		return ResponseEntity.ok(reviewService.getAllReviews());
	}

	// View Reviews for a specific Driver
	@GetMapping("/driver/{driverId}")
	public ResponseEntity<List<Review>> getReviewsByDriver(@PathVariable int driverId) {
		return ResponseEntity.ok(reviewService.getReviewsByDriverId(driverId));
	}

	// Delete Review
	// BUG FIX: Same PathVariable mismatch as GET endpoint.
	@DeleteMapping("/{reviewId}")
	public ResponseEntity<String> removeReview(@PathVariable int reviewId) {
		boolean deleted = reviewService.deleteReviewById(reviewId);
		if (!deleted) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Review Not Found");
		}
		return ResponseEntity.ok("Review Deleted Successfully");
	}
}
