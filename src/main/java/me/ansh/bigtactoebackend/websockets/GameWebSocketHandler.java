package me.ansh.bigtactoebackend.websockets;

import me.ansh.bigtactoebackend.model.GameSession;
import me.ansh.bigtactoebackend.repository.GameSessionRepository;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;
import java.net.URI;
import java.util.*;


public class GameWebSocketHandler extends TextWebSocketHandler {
    private final Map<String, Set<WebSocketSession>> sessionGroups = new HashMap<>();
    private final GameSessionRepository gameSessionRepository;

    public GameWebSocketHandler(GameSessionRepository gameSessionRepository) {
        this.gameSessionRepository = gameSessionRepository;
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        String sessionId = getSessionIdFromUri(session.getUri());

        Optional<GameSession> gameSessionOpt = gameSessionRepository.findById(sessionId);
        if (gameSessionOpt.isEmpty() || gameSessionOpt.get().isExpired()) {
            session.close(CloseStatus.NOT_ACCEPTABLE.withReason("Session expired"));
            System.out.println("Attempted connection to expired or non-existent session ID: " + sessionId);
        } else {
            sessionGroups.putIfAbsent(sessionId, new HashSet<>());
            sessionGroups.get(sessionId).add(session);
            System.out.println("Player connected to session ID: " + sessionId);
        }
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws IOException {
        String sessionId = getSessionIdFromUri(session.getUri());

        Set<WebSocketSession> sessions = sessionGroups.getOrDefault(sessionId, Collections.emptySet());
        for (WebSocketSession s : sessions) {
            if (s.isOpen()) {
                s.sendMessage(message);
            }
        }
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        String sessionId = getSessionIdFromUri(session.getUri());

        Set<WebSocketSession> sessions = sessionGroups.get(sessionId);
        if (sessions != null) {
            sessions.remove(session);
            for (WebSocketSession s : sessions) {
                if (s.isOpen()) {
                    s.sendMessage(new TextMessage("{\"event\": \"opponent-left\", \"message\": \"Your opponent has disconnected. You win!\"}"));
                }
            }
            if (sessions.isEmpty()) {
                sessionGroups.remove(sessionId);
                System.out.println("All players disconnected. Removing session ID: " + sessionId);
            }
        }

        System.out.println("Player disconnected from session ID: " + sessionId);
    }

    private String getSessionIdFromUri(URI uri) {
        if (uri == null || uri.getQuery() == null) return null;

        String[] params = uri.getQuery().split("&");
        for (String param : params) {
            String[] keyValue = param.split("=");
            if (keyValue.length == 2 && "sessionId".equals(keyValue[0])) {
                return keyValue[1];
            }
        }
        return null;
    }
}