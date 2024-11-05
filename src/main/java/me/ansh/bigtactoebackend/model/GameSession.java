package me.ansh.bigtactoebackend.model;

import me.ansh.bigtactoebackend.repository.GameSessionRepository;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "gamesessions")
public class GameSession {

    @Id
    private String id;
    private String boardState;
    private String status;

    public GameSession(String id, String boardState, String status){
        this.id = id;
        this.boardState = boardState;
        this.status = status;
    }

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
}
