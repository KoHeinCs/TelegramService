package com.aswetaw.telegram.dto;

import lombok.Data;

@Data
public class TelegramMessage {
    private LongMessageChat chat;
    private TelegramUserFrom from;
    private String text;
}
