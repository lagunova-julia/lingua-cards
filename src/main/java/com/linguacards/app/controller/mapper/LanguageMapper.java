package com.linguacards.app.controller.mapper;

import com.linguacards.app.controller.dto.LanguageDto;
import com.linguacards.app.service.models.Language;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        implementationName = "LanguageControllerMapperImpl",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public abstract class LanguageMapper {
    public abstract LanguageDto toDto(Language serviceModel);
}