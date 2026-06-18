package com.aswetaw.telegram.sender;



import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;


@Service
@Slf4j
public class TelegramBotSender {

    @Value("${dnt.telegram.bot.token}")
    private String botToken;

    private final RestTemplate restTemplate = new RestTemplate();


    public void sendTextMessage(Long chatId, String text) {

        String url = "https://api.telegram.org/bot" + botToken + "/sendMessage";

        try {
            Map<String, Object> request = new HashMap<>();
            request.put("chat_id", chatId);
            request.put("text", text);
            request.put("parse_mode", "Markdown");

            restTemplate.postForObject(url, request, String.class);

            log.info("Telegram message sent to chatId={}", chatId);

        } catch (Exception e) {
            log.error("Telegram send failed chatId={}", chatId, e);
        }
    }


}
