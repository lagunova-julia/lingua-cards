package com.linguacards.app.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.PersistenceCreator;
import org.springframework.data.relational.core.mapping.Table;


@Table(name = "translations")
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TranslationEntity {
    @Id
    private long id;

    private String translation;
    private long languageId;

    @PersistenceCreator
    private TranslationEntity(String translation, Long languageId) {
        this.translation = translation;
        this.languageId = languageId;
    }
}
