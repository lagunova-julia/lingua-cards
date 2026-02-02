package com.linguacards.app.repository.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

@Getter
@AllArgsConstructor
public enum LanguageCode {
    RUSSIAN ("ru", "Russian"),
    FRENCH ("fr", "French");
    private final String code;
    private final String name;

    public static LanguageCode fromString(String code) {
        return Arrays.stream(values())
                .filter(lc -> lc.code.equals(code))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Invalid language code: " + code));
    }

}
