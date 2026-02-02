package com.linguacards.app.controller;

import com.linguacards.app.controller.dto.WordDto;
import com.linguacards.app.service.WordService;
import com.linguacards.app.controller.mapper.WordControllerMapper;
import com.linguacards.app.service.models.Word;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/words")
public class WordController {
    private final WordService wordService;
    private final WordControllerMapper wordMapper;

    @GetMapping
    public List<WordDto> getAll() {
        List<Word> words = wordService.getAll();
        return words.stream()
                .map(wordMapper::toDto)
                .toList();
    }
}
