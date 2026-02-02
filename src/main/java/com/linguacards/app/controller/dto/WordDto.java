package com.linguacards.app.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
@AllArgsConstructor
public class WordDto {
    private final String text;
    private final List<TranslationDto> translations;
}
