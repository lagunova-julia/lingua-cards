package com.linguacards.app.service.models;

import com.linguacards.app.entity.TranslationEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Word {
    private long id;

    private String text;
    private long languageId;

    private Set<Translation> translations = new HashSet<>();
}
