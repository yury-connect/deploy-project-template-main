package com.itm.space.demodeploy.http;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.HashMap;
import java.util.Map;

@Component
public class TelegramSender {

    @Value("${telegram.token}")
    String botToken;
    @Value("${telegram.channel}")
    String channelId;
    RestClient restClient = RestClient.create();


    public void sendMessage(String message) throws JsonProcessingException {
        Map<String,String> payload = new HashMap<>();
        payload.put("chat_id", channelId);
        payload.put("text",message);

        String json = new ObjectMapper().writeValueAsString(payload);
        String result = restClient.post()
                .uri(String.format("https://api.telegram.org/bot%s/sendMessage", botToken))
                .contentType(MediaType.APPLICATION_JSON)
                .body(json)
                .retrieve()
                .body(String.class);

        System.out.println(result);
    }
}
