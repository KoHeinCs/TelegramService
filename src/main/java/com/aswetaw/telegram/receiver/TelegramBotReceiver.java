package com.aswetaw.telegram.receiver;


import com.aswetaw.telegram.dto.TelegramUpdateResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class TelegramBotReceiver {

    @Value("${dnt.telegram.bot.token}")
    private String botToken;

    private final RestTemplate restTemplate = new RestTemplate();

    private Long offset = 0L;

    public TelegramUpdateResponse getUpdates() {

        String url = "https://api.telegram.org/bot"
                + botToken
                + "/getUpdates?offset="
                + offset;

        ResponseEntity<TelegramUpdateResponse> response =
                restTemplate.exchange(
                        url,
                        HttpMethod.GET,
                        null,
                        TelegramUpdateResponse.class
                );

        return response.getBody();
    }

    public void updateOffset(Long newOffset) {
        this.offset = newOffset + 1;
    }
}


