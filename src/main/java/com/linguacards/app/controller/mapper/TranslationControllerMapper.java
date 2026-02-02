package com.linguacards.app.controller.mapper;

import com.linguacards.app.controller.dto.TranslationDto;
import com.linguacards.app.service.models.Translation;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

import java.util.Set;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public abstract class TranslationControllerMapper {
    public abstract TranslationDto toDto(Translation translation);
    public abstract Set<TranslationDto> toDtoSet(Set<Translation> translations);
}
