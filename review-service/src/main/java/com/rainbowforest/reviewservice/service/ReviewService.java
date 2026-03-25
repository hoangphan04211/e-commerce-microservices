package com.rainbowforest.reviewservice.service;

import com.rainbowforest.reviewservice.entity.Review;
import java.util.List;

public interface ReviewService {
    public List<Review> getAllReviews();
    public List<Review> getReviewsByProductId(Long productId);
    public Review addReview(Review review);
}
