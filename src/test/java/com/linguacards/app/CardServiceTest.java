package com.linguacards.app;

import com.linguacards.app.exception.ResourceNotFoundException;
import com.linguacards.app.repository.TranslationRepository;
import com.linguacards.app.repository.WordRepository;
import com.linguacards.app.repository.entity.TranslationEntity;
import com.linguacards.app.repository.entity.WordEntity;
import com.linguacards.app.service.CardService;
import com.linguacards.app.service.mapper.TranslationServiceMapper;
import com.linguacards.app.service.mapper.WordServiceMapper;
import com.linguacards.app.service.models.Card;
import com.linguacards.app.service.models.Translation;
import com.linguacards.app.service.models.Word;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CardServiceTest {
    @Mock
    private WordRepository wordRepository;
    @Mock
    private TranslationRepository translationRepository;
    @Mock
    private WordServiceMapper wordMapper;
    @Mock
    private TranslationServiceMapper translationMapper;
    @InjectMocks
    private CardService cardService;

    @Test
    void getRandomCard_shouldReturnCard() {
        WordEntity wordEntity = WordEntity.builder()
                .id(4L).text("жизнь").languageId(1L).build();
        TranslationEntity translationEntity = TranslationEntity.builder()
                .id(4L).text("la vie").languageId(2L).wordId(4L).build();
        Word word = Word.builder().id(4L).text("жизнь").languageCode("ru").build();
        Translation translation = Translation.builder()
                .id(4L).text("la vie").languageCode("fr").build();

        when(wordRepository.findRandomWordByLanguage("ru", "fr"))
                .thenReturn(Optional.of(wordEntity));
        when(translationRepository.findByWordIdAndLanguage(4L, "fr"))
                .thenReturn(Optional.of(translationEntity));
        when(wordMapper.toModel(wordEntity)).thenReturn(word);
        when(translationMapper.toModel(translationEntity)).thenReturn(translation);

        Card card = cardService.getRandomCard("ru", "fr");

        assertEquals("жизнь", card.getWordText());
        assertEquals("la vie", card.getTranslationText());
        assertEquals("ru", card.getFromLang());
        assertEquals("fr", card.getToLang());
    }

    @Test
    void getRandomCard_invalidLanguage_shouldThrow() {
        assertThrows(IllegalArgumentException.class,
                () -> cardService.getRandomCard("xx", "fr"));
    }

    @Test
    void getRandomCard_noWordFound_shouldThrow() {
        when(wordRepository.findRandomWordByLanguage("ru", "fr"))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> cardService.getRandomCard("ru", "fr"));
    }

    @Test
    void getRandomCard_noTranslation_shouldThrow() {
        WordEntity wordEntity = WordEntity.builder().id(1L).text("жизнь").languageId(1L).build();

        when(wordRepository.findRandomWordByLanguage("ru", "fr"))
                .thenReturn(Optional.of(wordEntity));
        when(translationRepository.findByWordIdAndLanguage(1L, "fr"))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> cardService.getRandomCard("ru", "fr"));
    }
}
