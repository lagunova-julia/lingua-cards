package com.linguacards.app.service.mapper;

import com.linguacards.app.entity.TranslationEntity;
import com.linguacards.app.service.models.Translation;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        implementationName = "TranslationServiceMapperImpl",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public abstract class TranslationMapper {
    public abstract Translation toServiceModel(TranslationEntity entity);
    public abstract TranslationEntity toEntity(Translation serviceModel);
}
