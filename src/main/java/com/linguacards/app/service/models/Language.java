package com.linguacards.app.service.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class Language {
    private final long id;
    private final String code;
    private final String name;
}
