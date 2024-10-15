package me.ansh.bigtactoebackend.repository;

import me.ansh.bigtactoebackend.model.GameSession;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface GameSessionRepository extends MongoRepository<GameSession, String> {
}
