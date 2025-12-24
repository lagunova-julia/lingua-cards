package com.linguacards.app.service.mapper;

import com.linguacards.app.entity.LanguageEntity;
import com.linguacards.app.service.models.Language;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        implementationName = "LanguageServiceMapperImpl",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public abstract class LanguageMapper {
    public abstract Language toServiceModel(LanguageEntity entity);
    public abstract LanguageEntity toEntity(Language serviceModel);
}