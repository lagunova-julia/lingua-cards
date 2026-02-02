package com.linguacards.app.controller;

import com.linguacards.app.controller.dto.CardDto;
import com.linguacards.app.controller.mapper.CardControllerMapper;
import com.linguacards.app.repository.entity.LanguageCode;
import com.linguacards.app.service.CardService;
import lombok.AllArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/cards")
public class CardController {
    private final CardService cardService;
    private final CardControllerMapper cardMapper;
    @GetMapping("/random")
    public CardDto getCard(
            @RequestParam String from,
            @RequestParam String to) throws BadRequestException {

        if (from == null || to == null || from.isBlank() || to.isBlank()) {
            throw new BadRequestException("Parameters 'from' and 'to' are required");
        }

        if (from.equals(to)) {
            throw new BadRequestException("Languages must be different");
        }

        try {
            LanguageCode.fromString(from);
            LanguageCode.fromString(to);
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("Invalid language code: " + e.getMessage());
        }

        return cardMapper.toDto(cardService.getRandomCard(from, to));
    }
}
