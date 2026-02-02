package com.linguacards.app.service.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Builder
@AllArgsConstructor
public class Word {
    private final long id;
    private final String text;
    private final String languageCode;
    private final Set<Translation> translations = new HashSet<>();
}
