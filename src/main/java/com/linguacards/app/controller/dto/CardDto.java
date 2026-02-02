package com.linguacards.app.controller.dto;

public record CardDto(Long wordId,
                      String wordText,
                      String translationText,
                      String fromLang,
                      String toLang) {
}
