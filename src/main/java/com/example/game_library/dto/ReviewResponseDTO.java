package com.example.game_library.dto;

import java.util.UUID;

public class ReviewResponseDTO {
    private UUID id;
    private String content;
    private int rating;

    public ReviewResponseDTO(UUID id, String content, int rating) {
        this.id = id;
        this.content = content;
        this.rating = rating;
    }

    public UUID getId() {
        return id;
    }

    public String getContent() {
        return content;
    }

    public int getRating() {
        return rating;
    }
}
