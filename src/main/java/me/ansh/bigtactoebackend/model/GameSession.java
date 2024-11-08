package me.ansh.bigtactoebackend.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "gamesessions")
public class GameSession {

    @Id
    private String id;
    private String boardState;
    private String status;
    private Instant createdAt;
    private Instant expiresAt;

    public GameSession(String id, String boardState, String status){
        this.id = id;
        this.boardState = boardState;
        this.status = status;
        this.createdAt = Instant.now();
        this.expiresAt = Instant.now().plusSeconds(120); // Expiration set to 2 minutes later
    }

    // Method to check if the session is expired
    public boolean isExpired() {
        return Instant.now().isAfter(expiresAt);
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getBoardState() {
        return boardState;
    }

    public void setBoardState(String boardState) {
        this.boardState = boardState;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(Instant expiresAt) {
        this.expiresAt = expiresAt;
    }
}
