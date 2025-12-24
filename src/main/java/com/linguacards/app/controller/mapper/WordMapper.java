package com.linguacards.app.controller.mapper;

import com.linguacards.app.controller.dto.WordDto;
import com.linguacards.app.service.models.Word;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        implementationName = "WordControllerMapperImpl",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public abstract class WordMapper {
    public abstract WordDto toDto(Word serviceModel);
}
