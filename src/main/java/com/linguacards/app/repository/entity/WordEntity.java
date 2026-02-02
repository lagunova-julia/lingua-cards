package com.linguacards.app.repository.entity;

import lombok.Builder;


@Builder
public record WordEntity(long id, String text, long languageId) {

}
