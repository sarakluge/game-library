package com.example.game_library.service;

import com.example.game_library.dto.ReviewRequestDTO;
import com.example.game_library.dto.ReviewResponseDTO;
import com.example.game_library.exception.ResourceNotFoundException;
import com.example.game_library.model.AppUser;
import com.example.game_library.model.Game;
import com.example.game_library.model.Review;
import com.example.game_library.repository.AppUserRepository;
import com.example.game_library.repository.GameRepository;
import com.example.game_library.repository.ReviewRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.nio.file.AccessDeniedException;
import java.util.List;
import java.util.UUID;

@Service
public class ReviewService {
    private final ReviewRepository reviewRepository;
    private final GameRepository gameRepository;
    private final AppUserRepository appUserRepository;


    public ReviewService(ReviewRepository reviewRepository, GameRepository gameRepository, AppUserRepository appUserRepository) {
        this.reviewRepository = reviewRepository;
        this.gameRepository = gameRepository;
        this.appUserRepository = appUserRepository;
    }

    public List<ReviewResponseDTO> getAllReviewDTOs() {
        return reviewRepository.findAll().stream()
                .map(this::convertToDto)
                .toList();
    }

    public ReviewResponseDTO getReviewDTOById(UUID id) {
        return convertToDto(getReviewById(id));
    }

    public List<ReviewResponseDTO> getReviewsByGameIdDTO(UUID gameId) {
        return getReviewsByGameId(gameId).stream()
                .map(this::convertToDto)
                .toList();
    }

    public ReviewResponseDTO createReviewDTO(UUID gameId, ReviewRequestDTO dto) {
        return convertToDto(createReview(gameId, dto));
    }

    public ReviewResponseDTO updateReviewDTO(UUID id, ReviewRequestDTO dto) throws AccessDeniedException {
        return convertToDto(updateReview(id, dto));
    }

    public List<Review> getAllReviews() {
        return reviewRepository.findAll();
    }

    public Review getReviewById(UUID id) {
        return reviewRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Review not found: " + id));
    }

    public List<Review> getReviewsByGameId(UUID gameId) {
        if (!gameRepository.existsById(gameId)) {
            throw new ResourceNotFoundException("Game not found: " + gameId);
        }
        return reviewRepository.findAllByGameId(gameId);
    }

    public Review createReview(UUID gameId, ReviewRequestDTO dto) {
        Game game = gameRepository.findById(gameId)
                .orElseThrow(() -> new ResourceNotFoundException("Game not found: " + gameId));

        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        AppUser user = appUserRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Review review = new Review(dto.getContent(), dto.getRating(), game);
        review.setCreatedBy(user);
        game.getReviews().add(review);

        return reviewRepository.save(review);
    }

    public Review updateReview(UUID id, ReviewRequestDTO dto) throws AccessDeniedException {
        Review review = getReviewById(id);
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        AppUser currentUser = appUserRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        boolean isAdmin = SecurityContextHolder.getContext().getAuthentication()
                .getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        if (!isAdmin && !review.getCreatedBy().getUsername().equals(currentUser.getUsername())) {
            throw new AccessDeniedException("You cannot edit this review");
        }

        review.setContent(dto.getContent());
        review.setRating(dto.getRating());
        return reviewRepository.save(review);
    }

    public void deleteReview(UUID id) throws AccessDeniedException {
        Review review = getReviewById(id);

        boolean isAdmin = SecurityContextHolder.getContext().getAuthentication()
                        .getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        if (!isAdmin) {
            throw new AccessDeniedException("Only admins can delete reviews");
        }

        reviewRepository.delete(review);
    }

    private ReviewResponseDTO convertToDto(Review review) {
        return new ReviewResponseDTO(
                review.getId(),
                review.getContent(),
                review.getRating()
        );
    }
}
