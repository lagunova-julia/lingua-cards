package com.linguacards.app.service;

import com.linguacards.app.entity.LanguageEntity;
import com.linguacards.app.entity.WordEntity;
import com.linguacards.app.repository.LanguageRepository;
import com.linguacards.app.repository.WordRepository;
import com.linguacards.app.service.mapper.LanguageMapper;
import com.linguacards.app.service.mapper.WordMapper;
import com.linguacards.app.service.models.Language;
import com.linguacards.app.service.models.Word;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class LanguageService {
    private final LanguageRepository languageRepository;
    private final LanguageMapper languageMapper;

    public List<Language> getAll() {
        List<LanguageEntity> languageEntities = languageRepository.findAll();
        return languageEntities.stream()
                .map(languageMapper::toServiceModel)
                .toList();
    }
}
