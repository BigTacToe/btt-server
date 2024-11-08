package me.ansh.bigtactoebackend.service;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import me.ansh.bigtactoebackend.repository.GameSessionRepository;
import org.springframework.stereotype.Component;

@Component
public class SessionExpirationService {

    private final GameSessionRepository gameSessionRepository;

    public SessionExpirationService(GameSessionRepository gameSessionRepository) {
        this.gameSessionRepository = gameSessionRepository;
        startExpirationTask();
    }

    private void startExpirationTask() {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        scheduler.scheduleAtFixedRate(this::expireSessions, 1, 1, TimeUnit.MINUTES);
    }

    private void expireSessions() {
        gameSessionRepository.findAll().forEach(session -> {
            if (session.isExpired()) {
                session.setStatus("EXPIRED");
                gameSessionRepository.save(session);
            }
        });
    }
}

