package me.ansh.bigtactoebackend.model;

import me.ansh.bigtactoebackend.repository.GameSessionRepository;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "gamesessions")
public class GameSession {

    @Id
    private String id;
    private String player1;
    private String player2;
    private String boardState;
    private String status;

    public GameSession(String id, String player1, String player2, String boardState, String status){
        this.id = id;
        this.player1 = player1;
        this.player2 = player2;
        this.boardState = boardState;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPlayer1() {
        return player1;
    }

    public void setPlayer1(String player1) {
        this.player1 = player1;
    }

    public String getPlayer2() {
        return player2;
    }

    public void setPlayer2(String player2) {
        this.player2 = player2;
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
