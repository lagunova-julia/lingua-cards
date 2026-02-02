package com.linguacards.app.controller.mapper;

import com.linguacards.app.controller.dto.WordDto;
import com.linguacards.app.service.models.Word;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        uses = TranslationControllerMapper.class
)
public abstract class WordControllerMapper {
    @Mapping(target = "translations", source = "translations")
    public abstract WordDto toDto(Word word);
}
