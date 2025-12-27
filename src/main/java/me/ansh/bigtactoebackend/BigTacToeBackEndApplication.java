package me.ansh.bigtactoebackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication
public class BigTacToeBackEndApplication {
    public static void main(String[] args) {
        SpringApplication.run(BigTacToeBackEndApplication.class, args);
    }
}
