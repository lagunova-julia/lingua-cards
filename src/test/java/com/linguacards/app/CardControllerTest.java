package com.linguacards.app;

import com.linguacards.app.controller.CardController;
import com.linguacards.app.controller.dto.CardDto;
import com.linguacards.app.controller.mapper.CardControllerMapper;
import com.linguacards.app.service.CardService;
import com.linguacards.app.service.models.Card;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class CardControllerTest {
    private MockMvc mockMvc;

    @Mock
    private CardService cardService;
    @Mock
    private CardControllerMapper cardMapper;

    @BeforeEach
    void setUp() {
        CardController controller = new CardController(cardService, cardMapper);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void getCard_shouldReturnCard() throws Exception {
        Card card = new Card(6L, "кот", "le chat", "ru", "fr");
        CardDto dto = new CardDto(6L, "кот", "le chat", "ru", "fr");

        when(cardService.getRandomCard("ru", "fr")).thenReturn(card);
        when(cardMapper.toDto(card)).thenReturn(dto);

        mockMvc.perform(get("/api/v1/cards/random")
                        .param("from", "ru")
                        .param("to", "fr"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.wordText").value("кот"))
                .andExpect(jsonPath("$.translationText").value("le chat"));
    }

    @Test
    void getCard_missingParams_shouldReturnBadRequest() throws Exception {
        mockMvc.perform(get("/api/v1/cards/random"))
                .andExpect(status().isBadRequest());
    }
}
