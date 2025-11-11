package org.example.userservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.example.userservice.dto.ReviewDTO;
import org.example.userservice.dto.ReviewResponseDTO;
import org.example.userservice.model.Review;
import org.example.userservice.service.ReviewService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@Tag(name = "Reviews", description = "API для работы с отзывами")
@RequestMapping("/api/users")
public class ReviewRestController
{
    private final ReviewService reviewService;
    private final ModelMapper modelMapper;

    @Autowired
    public ReviewRestController(ReviewService reviewService, ModelMapper modelMapper) {
        this.reviewService = reviewService;
        this.modelMapper = modelMapper;
    }

    @GetMapping("/reviews")
    @Operation(summary = "Получить все отзывы")
    public ResponseEntity<List<ReviewResponseDTO>> getAllReviews() {
        List<ReviewResponseDTO> reviews = reviewService.findAll().stream()
                .map(this::convertFrom)
                .collect(Collectors.toList());
        return ResponseEntity.ok(reviews);
    }

    @PostMapping("/review")
    @Operation(summary = "Создать новый отзыв")
    public ResponseEntity<?> createReview(@RequestBody @Valid ReviewDTO reviewDTO, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest().body(bindingResult.getAllErrors());
        }

        Review review = convertFrom(reviewDTO);
        reviewService.save(review, reviewDTO.getUsername());

        ReviewResponseDTO responseDTO = convertFrom(review);
        return ResponseEntity.status(201).body(responseDTO);
    }

    private ReviewResponseDTO convertFrom(Review review) {
        return modelMapper.map(review, ReviewResponseDTO.class);
    }

    private Review convertFrom(ReviewDTO reviewDTO) {
        return modelMapper.map(reviewDTO, Review.class);
    }

}
