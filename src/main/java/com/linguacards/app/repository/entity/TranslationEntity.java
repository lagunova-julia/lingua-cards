package com.linguacards.app.repository.entity;

import lombok.Builder;


@Builder
public record TranslationEntity(long id, String text, long languageId, long wordId) {

}
