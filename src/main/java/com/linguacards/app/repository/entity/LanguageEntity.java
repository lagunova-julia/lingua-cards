package com.linguacards.app.repository.entity;

import lombok.Builder;

@Builder
public record LanguageEntity(long id, String code, String name) {

}
