package com.linguacards.app.service;

import com.linguacards.app.entity.WordEntity;
import com.linguacards.app.exception.ResourceNotFoundException;
import com.linguacards.app.repository.WordRepository;
import com.linguacards.app.service.mapper.WordMapper;
import com.linguacards.app.service.models.Word;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class WordService {
    private final WordRepository wordRepository;
    private final WordMapper wordMapper;

    public List<Word> getAll() {
        List<WordEntity> wordEntities = wordRepository.findAll();
        return wordEntities.stream()
                .map(wordMapper::toServiceModel)
                .toList();
    }

    public Word getById(@PathVariable Long id) {
        var word = wordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Not Found: " + id));

        return wordMapper.toServiceModel(word);
    }
}
