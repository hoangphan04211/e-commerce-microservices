package com.rainbowforest.reviewservice.controller;

import com.rainbowforest.reviewservice.entity.Review;
import com.rainbowforest.reviewservice.http.header.HeaderGenerator;
import com.rainbowforest.reviewservice.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;
    
    @Autowired
    private HeaderGenerator headerGenerator;

    @GetMapping
    public ResponseEntity<List<Review>> getAllReviews(){
        List<Review> reviews =  reviewService.getAllReviews();
        return new ResponseEntity<List<Review>>(
                reviews,
                headerGenerator.getHeadersForSuccessGetMethod(),
                HttpStatus.OK);
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<List<Review>> getReviewsByProductId(@PathVariable Long productId){
        List<Review> reviews = reviewService.getReviewsByProductId(productId);
        return new ResponseEntity<List<Review>>(
                reviews,
                headerGenerator.getHeadersForSuccessGetMethod(),
                HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Review> addReview(@RequestBody Review review, HttpServletRequest request){
        Review newReview = reviewService.addReview(review);
        return new ResponseEntity<Review>(
                newReview,
                headerGenerator.getHeadersForSuccessPostMethod(request, newReview.getId()),
                HttpStatus.CREATED);
    }
}
