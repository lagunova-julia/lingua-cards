package com.linguacards.app.service;

import com.linguacards.app.exception.ResourceNotFoundException;
import com.linguacards.app.repository.TranslationRepository;
import com.linguacards.app.repository.WordRepository;
import com.linguacards.app.repository.entity.LanguageCode;
import com.linguacards.app.repository.entity.TranslationEntity;
import com.linguacards.app.repository.entity.WordEntity;
import com.linguacards.app.service.mapper.TranslationServiceMapper;
import com.linguacards.app.service.mapper.WordServiceMapper;
import com.linguacards.app.service.models.Card;
import com.linguacards.app.service.models.Translation;
import com.linguacards.app.service.models.Word;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CardService {
    private final WordRepository wordRepository;
    private final TranslationRepository translationRepository;
    private final WordServiceMapper wordServiceMapper;
    private final TranslationServiceMapper translationServiceMapper;
    
    public Card getRandomCard(String fromLang, String toLang) {

        LanguageCode from = LanguageCode.fromString(fromLang);
        LanguageCode to = LanguageCode.fromString(toLang);

        WordEntity wordEntity = wordRepository.findRandomWordByLanguage(
                from.getCode(),
                to.getCode()
        ).orElseThrow(() -> new ResourceNotFoundException(
                "No words with translation found for language pair: " + from + " to " + to
        ));

        TranslationEntity translationEntity = translationRepository.findByWordIdAndLanguage(
                wordEntity.id(),
                to.getCode()
        ).orElseThrow(() -> new ResourceNotFoundException(
                "Translation not found for word ID: " + wordEntity.id()
        ));

        Word word = wordServiceMapper.toModel(wordEntity);
        Translation translation = translationServiceMapper.toModel(translationEntity);

        word.getTranslations().add(translation);

        return new Card(
                word.getId(),
                word.getText(),
                translation.getText(),
                from.getCode(),
                to.getCode()
        );
    }
}
