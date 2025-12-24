package com.linguacards.app.controller;

import com.linguacards.app.controller.dto.LanguageDto;
import com.linguacards.app.service.LanguageService;
import com.linguacards.app.controller.mapper.LanguageMapper;
import com.linguacards.app.service.models.Language;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
//@RequiredArgsConstructor
@AllArgsConstructor
@RequestMapping("/apiV1/languages")
public class LanguageController {
    private final LanguageService languageService;
    private final LanguageMapper languageMapper;

    @GetMapping
    public List<LanguageDto> index() {
        List<Language> words = languageService.getAll();
        return words.stream()
                .map(languageMapper::toDto)
                .toList();
    }
}
