package com.linguacards.app.service.mapper;

import com.linguacards.app.repository.entity.LanguageEntity;
import com.linguacards.app.service.models.Language;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public abstract class LanguageServiceMapper {
    public abstract Language toModel(LanguageEntity entity);
}