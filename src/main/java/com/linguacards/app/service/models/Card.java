package com.linguacards.app.service.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class Card {
    private final Long wordId;
    private final String wordText;
    private final String translationText;
    private final String fromLang;
    private final String toLang;
}
