package com.example.game_library.repository;

import com.example.game_library.model.Game;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface GameRepository extends JpaRepository<Game, UUID> {
    List<Game> findByGenreIgnoreCase(String genre);
    List<Game> findByRatingGreaterThan(int rating);
    List<Game> findByTitleContainingIgnoreCase(String titlePart);

}
