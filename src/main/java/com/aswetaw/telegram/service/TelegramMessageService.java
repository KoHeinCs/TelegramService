package com.aswetaw.telegram.service;


import com.aswetaw.telegram.receiver.TelegramBotReceiver;
import com.aswetaw.telegram.sender.TelegramBotSender;
import com.aswetaw.telegram.dto.TelegramResult;
import com.aswetaw.telegram.dto.TelegramUpdateResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TelegramMessageService {

    private final TelegramBotReceiver telegramBotReceiver;
    private final TelegramBotSender telegramBotSender;

    public void processUpdates() {

        TelegramUpdateResponse response = telegramBotReceiver.getUpdates();

        if (response == null || response.getResult() == null) return;

        for (TelegramResult update : response.getResult()) {

            if (update.getMessage() != null) {

                Long chatId = update.getMessage().getChat().getId();
                String text = update.getMessage().getText();
                String username = update.getMessage().getFrom().getUsername();

                if ("/start".equals(text)) {
                    System.out.println("======================================");
                    System.out.println("Saved chatId: " + chatId);
                    System.out.println("text: "+text);
                    System.out.println("username: "+username);
                }

                // important: move offset forward
                telegramBotReceiver.updateOffset(update.getUpdate_id());
            }
        }
    }

    //@Scheduled(fixedDelay = 3000) // every 3 seconds
    public void pollTelegram() {
        processUpdates();
    }

   @Scheduled(fixedDelay = 10000) // every 3 seconds
    void sendNoti(){
        System.out.println("sendNoti ========== ");
        telegramBotSender.sendTextMessage(1234567890L,"Ready To Start Truck Management System");
    }


}
