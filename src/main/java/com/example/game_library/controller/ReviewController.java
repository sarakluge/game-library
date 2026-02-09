package com.example.game_library.controller;

import com.example.game_library.dto.ReviewRequestDTO;
import com.example.game_library.dto.ReviewResponseDTO;
import com.example.game_library.service.ReviewService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.nio.file.AccessDeniedException;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api/reviews")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @GetMapping
    public List<ReviewResponseDTO> getAllReviews() {
        return reviewService.getAllReviewDTOs();
    }

    @GetMapping("/{id}")
    public ReviewResponseDTO getReviewById(@PathVariable UUID id) {
        return reviewService.getReviewDTOById(id);
    }

    @GetMapping("/game/{gameId}")
    public List<ReviewResponseDTO> getReviewsByGameId(@PathVariable UUID gameId) {
        return reviewService.getReviewsByGameIdDTO(gameId);
    }

    @PostMapping("/game/{gameId}")
    @ResponseStatus(HttpStatus.CREATED)
    public ReviewResponseDTO createReview(
            @PathVariable UUID gameId,
            @Valid @RequestBody ReviewRequestDTO dto
    ) {
        return reviewService.createReviewDTO(gameId, dto);
    }

    @PutMapping("/{id}")
    public ReviewResponseDTO updateReview(@PathVariable UUID id, @Valid @RequestBody ReviewRequestDTO dto) throws AccessDeniedException {
        return reviewService.updateReviewDTO(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteReview(@PathVariable UUID id) throws AccessDeniedException {
        reviewService.deleteReview(id);
    }
}
