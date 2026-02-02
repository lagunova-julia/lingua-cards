package com.linguacards.app.service;

import com.linguacards.app.repository.TranslationRepository;
import com.linguacards.app.repository.entity.TranslationEntity;
import com.linguacards.app.repository.entity.WordEntity;
import com.linguacards.app.repository.WordRepository;
import com.linguacards.app.service.mapper.TranslationServiceMapper;
import com.linguacards.app.service.mapper.WordServiceMapper;
import com.linguacards.app.service.models.Word;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WordService {
    private final WordRepository wordRepository;
    private final TranslationRepository translationRepository;
    private final WordServiceMapper wordMapper;
    private final TranslationServiceMapper translationServiceMapper;

    public List<Word> getAll() {
        List<WordEntity> wordEntities = wordRepository.findAll();
        return wordEntities.stream()
                .map(entity -> {
                    Word word = wordMapper.toModel(entity);
                    List<TranslationEntity> translationEntities = translationRepository
                            .findByWordId(entity.id());

                    translationEntities.forEach(transEntity ->
                            word.getTranslations().add(translationServiceMapper.toModel(transEntity))
                    );

                    return word;
                })
                .toList();
    }

}
