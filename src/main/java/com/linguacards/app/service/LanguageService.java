package com.linguacards.app.service;

import com.linguacards.app.repository.entity.LanguageEntity;
import com.linguacards.app.repository.LanguageRepository;
import com.linguacards.app.service.mapper.LanguageServiceMapper;
import com.linguacards.app.service.models.Language;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LanguageService {
    private final LanguageRepository languageRepository;
    private final LanguageServiceMapper languageMapper;

    public List<Language> getAll() {
        List<LanguageEntity> languageEntities = languageRepository.findAll();
        return languageEntities.stream()
                .map(languageMapper::toModel)
                .toList();
    }
}
