package me.ansh.bigtactoebackend.controller;

import me.ansh.bigtactoebackend.model.GameSession;
import me.ansh.bigtactoebackend.repository.GameSessionRepository;
import me.ansh.bigtactoebackend.webhooks.DiscordWebhookService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;
import java.time.Instant;
import java.util.Optional;

@RestController
@RequestMapping("/api/games")
public class GameSessionController {

    @Autowired
    private DiscordWebhookService discordWebhookService;
    @Autowired
    private GameSessionRepository gameSessionRepository;

    @PostMapping("/create")
    public ResponseEntity<GameSession> createGameSession(@RequestBody GameSession gameSession) {
        gameSession.setStatus("OPEN");
        gameSession.setBoardState("");
        gameSession.setCreatedAt(Instant.now());
        gameSession.setExpiresAt(Instant.now().plus(Duration.ofMinutes(2)));
        GameSession createdSession = gameSessionRepository.save(gameSession);
        discordWebhookService.sendGameCreatedNotification(createdSession.getId());
        return ResponseEntity.ok(createdSession);
    }

    @PostMapping("/join/{sessionID}")
    public ResponseEntity<GameSession> joinGameSession(@PathVariable String sessionID) {
        Optional<GameSession> optionalSession = gameSessionRepository.findById(sessionID);
        if(optionalSession.isPresent()) {
            GameSession gameSession = optionalSession.get();
            if("OPEN".equals(gameSession.getStatus())) {
                gameSession.setStatus("PLAYING");
                gameSessionRepository.save(gameSession);
                return ResponseEntity.ok(gameSession);
            } else {
                return ResponseEntity.badRequest().body(null);
            }
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/status/{sessionID}")
    public ResponseEntity<String> getGameSessionStatus(@PathVariable String sessionID) {
        Optional<GameSession> optionalSession = gameSessionRepository.findById(sessionID);

        if(optionalSession.isPresent()) {
            GameSession gameSession = optionalSession.get();
            return ResponseEntity.ok(gameSession.getStatus());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
