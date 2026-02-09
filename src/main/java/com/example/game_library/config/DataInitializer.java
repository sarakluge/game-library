package com.example.game_library.config;

import com.example.game_library.dto.GameRequestDTO;
import com.example.game_library.dto.ReviewRequestDTO;
import com.example.game_library.model.AppUser;
import com.example.game_library.model.Game;
import com.example.game_library.repository.AppUserRepository;
import com.example.game_library.service.GameService;
import com.example.game_library.service.ReviewService;
import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitializer {

    private final GameService gameService;
    private final ReviewService reviewService;

    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(GameService gameService, ReviewService reviewService, AppUserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.gameService = gameService;
        this.reviewService = reviewService;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostConstruct
    @Transactional
    public void init() {
        if (gameService.getAllGames().isEmpty()) {

            // Skapa spel
            Game g1 = gameService.createGame(new GameRequestDTO("Elden Ring", "RPG", 10, 2022));
            Game g2 = gameService.createGame(new GameRequestDTO("Stardew Valley", "Simulation", 9, 2016));
            Game g3 = gameService.createGame(new GameRequestDTO("Minecraft", "Sandbox", 10, 2011));
            Game g4 = gameService.createGame(new GameRequestDTO("Hades", "Rogue-like", 9, 2020));
            Game g5 = gameService.createGame(new GameRequestDTO("The Witcher 3", "RPG", 10, 2015));
            Game g6 = gameService.createGame(new GameRequestDTO("Cyberpunk 2077", "RPG", 7, 2020));
            Game g7 = gameService.createGame(new GameRequestDTO("Among Us", "Party", 8, 2018));
            Game g8 = gameService.createGame(new GameRequestDTO("Celeste", "Platformer", 9, 2018));
            Game g9 = gameService.createGame(new GameRequestDTO("Terraria", "Sandbox", 9, 2011));
            Game g10 = gameService.createGame(new GameRequestDTO("Hollow Knight", "Metroidvania", 10, 2017));

        }

        for (Game game : gameService.getAllGames()) {
            if (game.getReviews().isEmpty()) {
                reviewService.createReview(game.getId(), new ReviewRequestDTO("Absolutely amazing!", 10));
                reviewService.createReview(game.getId(), new ReviewRequestDTO("Challenging but fun.", 9));
                reviewService.createReview(game.getId(), new ReviewRequestDTO("Love this game!", 9));
                reviewService.createReview(game.getId(), new ReviewRequestDTO("Would recommend.", 10));
            }
        }

        if (userRepository.count() == 0) {

            AppUser admin = new AppUser(
                    "admin",
                    passwordEncoder.encode("admin123"),
                    "ROLE_ADMIN"
            );

            AppUser user = new AppUser(
                    "gamer",
                    passwordEncoder.encode("user123"),
                    "ROLE_USER"
            );

            userRepository.save(admin);
            userRepository.save(user);

            System.out.println("Created admin + gamer users");
        }
    }
}
