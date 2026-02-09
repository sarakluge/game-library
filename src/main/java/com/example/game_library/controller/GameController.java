package com.example.game_library.controller;

import com.example.game_library.dto.GameRequestDTO;
import com.example.game_library.dto.GameResponseDTO;
import com.example.game_library.service.GameService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api/games")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping
    public List<GameResponseDTO> getAllGames() {
        return gameService.getAllGamesDTO();
    }

    @GetMapping("/{id}")
    public GameResponseDTO getGameById(@PathVariable UUID id) {
        return gameService.getGameByIdDTO(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GameResponseDTO createGame(@Valid @RequestBody GameRequestDTO dto) {
        return gameService.createGameDTO(dto);
    }

    @PutMapping("/{id}")
    public GameResponseDTO updateGame(@PathVariable UUID id, @Valid @RequestBody GameRequestDTO dto) {
        return gameService.updateGameDTO(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteGame(@PathVariable UUID id) {
        gameService.deleteGame(id);
    }

    @GetMapping("/search/genre")
    public List<GameResponseDTO> searchByGenre(@RequestParam String genre) {
        return gameService.getGamesByGenreDTO(genre);
    }

    @GetMapping("/search/rating")
    public List<GameResponseDTO> filterByRating(@RequestParam int minRating) {
        return gameService.getGamesWithRatingGreaterThanDTO(minRating);
    }

    @GetMapping("/search/title")
    public List<GameResponseDTO> searchByTitle(@RequestParam String titlePart) {
        return gameService.searchGamesByTitleDTO(titlePart);
    }


}
