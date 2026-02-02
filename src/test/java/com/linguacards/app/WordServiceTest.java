package com.linguacards.app;

import com.linguacards.app.repository.TranslationRepository;
import com.linguacards.app.repository.WordRepository;
import com.linguacards.app.repository.entity.TranslationEntity;
import com.linguacards.app.repository.entity.WordEntity;
import com.linguacards.app.service.WordService;
import com.linguacards.app.service.mapper.TranslationServiceMapper;
import com.linguacards.app.service.mapper.WordServiceMapper;
import com.linguacards.app.service.models.Translation;
import com.linguacards.app.service.models.Word;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class WordServiceTest {
    @Mock
    private WordRepository wordRepository;
    @Mock
    private TranslationRepository translationRepository;
    @Mock
    private WordServiceMapper wordMapper;
    @Mock
    private TranslationServiceMapper translationMapper;
    @InjectMocks
    private WordService wordService;

    @Test
    void getAll_shouldReturnWordsWithTranslations() {
        WordEntity wordEntity = WordEntity.builder()
                .id(1L).text("жизнь").languageId(1L).build();
        TranslationEntity transEntity = TranslationEntity.builder()
                .id(1L).text("la vie").languageId(2L).wordId(1L).build();
        Word word = Word.builder().id(1L).text("жизнь").languageCode("ru").build();
        Translation translation = Translation.builder()
                .id(1L).text("la vie").languageCode("fr").build();

        when(wordRepository.findAll()).thenReturn(List.of(wordEntity));
        when(translationRepository.findByWordId(1L)).thenReturn(List.of(transEntity));
        when(wordMapper.toModel(wordEntity)).thenReturn(word);
        when(translationMapper.toModel(transEntity)).thenReturn(translation);

        List<Word> result = wordService.getAll();

        assertEquals(1, result.size());
        assertEquals("жизнь", result.get(0).getText());
        assertEquals(1, result.get(0).getTranslations().size());
        assertTrue(result.get(0).getTranslations().contains(translation));
    }
    @Test
    void getAll_noWords_shouldReturnEmptyList() {
        when(wordRepository.findAll()).thenReturn(Collections.emptyList());

        List<Word> result = wordService.getAll();

        assertTrue(result.isEmpty());
    }

    @Test
    void getAll_wordWithoutTranslations_shouldReturnEmptyTranslations() {
        WordEntity wordEntity = WordEntity.builder().id(1L).text("слово").languageId(1L).build();
        Word word = Word.builder().id(1L).text("слово").languageCode("ru").build();

        when(wordRepository.findAll()).thenReturn(List.of(wordEntity));
        when(translationRepository.findByWordId(1L)).thenReturn(Collections.emptyList());
        when(wordMapper.toModel(wordEntity)).thenReturn(word);

        List<Word> result = wordService.getAll();

        assertEquals(1, result.size());
        assertTrue(result.get(0).getTranslations().isEmpty());
    }
}
