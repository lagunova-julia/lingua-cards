package com.linguacards.app.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.PersistenceCreator;
import org.springframework.data.relational.core.mapping.MappedCollection;
import org.springframework.data.relational.core.mapping.Table;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


@Table(name = "words")
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class WordEntity {
    @Id
    private long id;

    private String text;
    private long languageId;

    @MappedCollection(idColumn = "word_id", keyColumn = "id")
    private Set<TranslationEntity> translations = new HashSet<>();

    @PersistenceCreator
    private WordEntity(String text, Long languageId) {
        this.text = text;
        this.languageId = languageId;
        this.translations = new HashSet<>();
    }
}
