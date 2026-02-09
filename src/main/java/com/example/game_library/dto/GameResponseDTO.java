package com.example.game_library.dto;

import java.util.List;
import java.util.UUID;

public class GameResponseDTO {

    private UUID id;
    private String title;
    private String genre;
    private int rating;
    private int releaseYear;
    private List<ReviewResponseDTO> reviews;


    public GameResponseDTO(UUID id, String title, String genre, int rating, int releaseYear, List<ReviewResponseDTO> reviews) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.rating = rating;
        this.releaseYear = releaseYear;
        this.reviews = reviews;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }

    public int getReleaseYear() { return releaseYear; }
    public void setReleaseYear(int releaseYear) { this.releaseYear = releaseYear; }

    public List<ReviewResponseDTO> getReviews() {
        return reviews;
    }
}
