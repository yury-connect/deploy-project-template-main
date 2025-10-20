package com.itm.space.demodeploy.http;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.HashMap;
import java.util.Map;


@Component
@Slf4j
public class TelegramSender {

    @Value("${telegram.token}")
    private String botToken;

    @Value("${telegram.channel}")
    private String channelId;

    private final RestClient restClient;
    private final ObjectMapper objectMapper;


    public TelegramSender() {
        this.restClient = RestClient.create();
        this.objectMapper = new ObjectMapper();
    }


    public void sendMessage(String message) {
        Map<String,String> payload = new HashMap<>();
        payload.put("chat_id", channelId);
        payload.put("text", message);
        payload.put("parse_mode", "HTML"); // Поддержка HTML разметки


        try {
            String json = objectMapper.writeValueAsString(payload);

            String result = restClient.post()
                    .uri(String.format("https://api.telegram.org/bot%s/sendMessage", botToken))
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(json)
                    .retrieve()
                    .body(String.class);
            log.debug("Сообщение успешно отправлено в Telegram. Response: {}: ", result);

        } catch (JsonProcessingException e) {
            log.error("Ошибка сериализации JSON при отправке сообщения в Telegram: {}", e.getMessage());

        } catch (Exception e) {
            log.error("Ошибка при отправке сообщения в Telegram: {}", e.getMessage());

        }
    }
}
