package com.aswetaw.telegram.dto;

import lombok.Data;

@Data
public class TelegramResult {
    private Long update_id;
    private TelegramMessage message;
}
