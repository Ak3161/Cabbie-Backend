package com.example.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.Entity.Review;
import com.example.Repository.ReviewRepository;

@Service
public class ReviewService {

	private final ReviewRepository reviewRepository;

	public ReviewService(ReviewRepository reviewRepository) {
		this.reviewRepository = reviewRepository;
	}

	public Review saveReview(Review review) {
		return reviewRepository.save(review);
	}

	public Review getReviewById(int id) {
		return reviewRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Review not found with id: " + id));
	}

	public List<Review> getAllReviews() {
		return reviewRepository.findAll();
	}

	public List<Review> getReviewsByDriverId(int driverId) {
		return reviewRepository.findByDriverDriverId(driverId);
	}

	public boolean deleteReviewById(int id) {
		if (!reviewRepository.existsById(id)) {
			return false;
		}
		reviewRepository.deleteById(id);
		return true;
	}
}
