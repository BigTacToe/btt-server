package me.ansh.bigtactoebackend.webhooks;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class DiscordWebhookService {

    @Value("${discord.webhook.url}")
    private String webhookUrl;

    public final RestTemplate restTemplate = new RestTemplate();

    public void sendGameCreatedNotification(String gameId){
        String message = "🎮 A new game has been created! Game ID: " + gameId;

        Map<String, String> payload = new HashMap<>();
        payload.put("content", message);

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Type", "application/json");

        HttpEntity<Map<String, String>> request = new HttpEntity<>(payload, headers);

        ResponseEntity<String> response = restTemplate.exchange(
                webhookUrl,
                HttpMethod.POST,
                request,
                String.class
        );

        if(response.getStatusCode() == HttpStatus.NO_CONTENT){
            System.out.println("Discord notification sent successfully!");
        } else {
            System.err.println("Failed to send Discord notification: " + response.getStatusCode());
        }
    }
}
