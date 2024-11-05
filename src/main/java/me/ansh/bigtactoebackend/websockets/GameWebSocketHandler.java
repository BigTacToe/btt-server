package me.ansh.bigtactoebackend.websockets;

import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;
import java.net.URI;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class GameWebSocketHandler extends TextWebSocketHandler {
    private final Map<String, Set<WebSocketSession>> sessionGroups = new HashMap<>();

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        String sessionId = getSessionIdFromUri(session.getUri());

        if (sessionId == null || sessionId.isEmpty()) {
            sessionId = "default";
        }

        sessionGroups.putIfAbsent(sessionId, new HashSet<>());
        sessionGroups.get(sessionId).add(session);
        System.out.println("Player connected to session ID: " + sessionId);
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
            if (sessions.isEmpty()) {
                sessionGroups.remove(sessionId);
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