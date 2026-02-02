package com.linguacards.app.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class TranslationDto {
    private final String text;
    private final String languageCode;
}
