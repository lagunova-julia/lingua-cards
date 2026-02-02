package com.linguacards.app;

import com.linguacards.app.controller.WordController;
import com.linguacards.app.controller.dto.TranslationDto;
import com.linguacards.app.controller.dto.WordDto;
import com.linguacards.app.controller.mapper.WordControllerMapper;
import com.linguacards.app.service.WordService;
import com.linguacards.app.service.models.Word;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class WordControllerTest {
    private MockMvc mockMvc;

    @Mock
    private WordService wordService;
    @Mock private WordControllerMapper wordMapper;

    @BeforeEach
    void setUp() {
        WordController controller = new WordController(wordService, wordMapper);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void getAll_shouldReturnWords() throws Exception {
        Word word = Word.builder()
                .id(1L).text("жизнь").languageCode("ru").build();
        WordDto dto = WordDto.builder()
                .text("жизнь")
                .translations(List.of(
                        TranslationDto.builder().text("la vie").languageCode("fr").build()
                ))
                .build();

        when(wordService.getAll()).thenReturn(List.of(word));
        when(wordMapper.toDto(word)).thenReturn(dto);

        mockMvc.perform(get("/api/v1/words"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].text").value("жизнь"))
                .andExpect(jsonPath("$[0].translations[0].text").value("la vie"));
    }

    @Test
    void getAll_noWords_shouldReturnEmptyList() throws Exception {
        when(wordService.getAll()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/v1/words"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$").isEmpty());
    }
}
