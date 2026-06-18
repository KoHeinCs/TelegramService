package com.aswetaw.telegram.dto;

import lombok.Data;

import java.util.List;

@Data
public class TelegramUpdateResponse {
    private boolean ok;
    private List<TelegramResult> result;
}
