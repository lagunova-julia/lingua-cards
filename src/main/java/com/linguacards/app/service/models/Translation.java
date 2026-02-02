package com.linguacards.app.service.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class Translation {
    private final long id;
    private final String text;
    private final String languageCode;
}
