package com.linguacards.app.service.mapper;

import com.linguacards.app.exception.ResourceNotFoundException;
import com.linguacards.app.repository.LanguageRepository;
import com.linguacards.app.repository.entity.LanguageEntity;
import com.linguacards.app.repository.entity.WordEntity;
import com.linguacards.app.service.models.Word;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class WordServiceMapper {
    private final LanguageRepository languageRepository;

    public Word toModel(WordEntity entity) {
        LanguageEntity language = languageRepository.findById(entity.languageId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Language not found with ID: " + entity.languageId()
                ));

        return Word.builder()
                .id(entity.id())
                .text(entity.text())
                .languageCode(language.code())
                .build();
    }
}
