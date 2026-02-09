package com.example.game_library.service;

import com.example.game_library.dto.GameRequestDTO;
import com.example.game_library.dto.GameResponseDTO;
import com.example.game_library.dto.ReviewResponseDTO;
import com.example.game_library.exception.ResourceNotFoundException;
import com.example.game_library.model.Game;
import com.example.game_library.repository.GameRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class GameService {
    private final GameRepository gameRepository;

    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public List<GameResponseDTO> getAllGamesDTO() {
        return gameRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public GameResponseDTO getGameByIdDTO(UUID id) {
        return convertToDTO((getGameById(id)));
    }

    public GameResponseDTO createGameDTO(GameRequestDTO dto) {
        Game saved = createGame(dto);
        return convertToDTO(saved);
    }

    public GameResponseDTO updateGameDTO(UUID id, GameRequestDTO dto) {
        Game updated = updateGame(id, dto);
        return convertToDTO(updated);
    }

    public List<GameResponseDTO> getGamesByGenreDTO(String genre) {
        return getGamesByGenre(genre)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public List<GameResponseDTO> getGamesWithRatingGreaterThanDTO(int rating) {
        return getGamesWithRatingGreaterThan(rating)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public List<GameResponseDTO> searchGamesByTitleDTO(String titlePart) {
        return searchGamesByTitle(titlePart)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public List<Game> getAllGames() {
        return gameRepository.findAll();
    }

    public Game getGameById(UUID id) {
        return gameRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Game not found with ID: " + id));
    }

    public Game createGame(GameRequestDTO dto) {
        Game game = new Game(dto.getTitle(), dto.getGenre(), dto.getRating(), dto.getReleaseYear());
        return gameRepository.save(game);
    }

    public Game updateGame(UUID id, GameRequestDTO dto) {
        Game existing = getGameById(id);
        existing.setTitle(dto.getTitle());
        existing.setGenre(dto.getGenre());
        existing.setRating(dto.getRating());
        existing.setReleaseYear(dto.getReleaseYear());
        return gameRepository.save(existing);
    }

    public void deleteGame(UUID id) {
        Game game = getGameById(id);
        gameRepository.delete(game);
    }

    public List<Game> getGamesByGenre(String genre) {
        return gameRepository.findByGenreIgnoreCase(genre);
    }

    public List<Game> getGamesWithRatingGreaterThan(int rating) {
        return gameRepository.findByRatingGreaterThan(rating);
    }

    public List<Game> searchGamesByTitle(String titlePart) {
        return gameRepository.findByTitleContainingIgnoreCase(titlePart);
    }

    private GameResponseDTO convertToDTO(Game game) {
        List<ReviewResponseDTO> reviewDTOs = game.getReviews()
                .stream()
                .map(r -> new ReviewResponseDTO(r.getId(), r.getContent(), r.getRating()))
                .toList();

        return new GameResponseDTO(
                game.getId(),
                game.getTitle(),
                game.getGenre(),
                game.getRating(),
                game.getReleaseYear(),
                reviewDTOs
        );
    }
}
