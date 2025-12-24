package com.linguacards.app.service.mapper;

import com.linguacards.app.entity.WordEntity;
import com.linguacards.app.service.models.Word;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        implementationName = "WordServiceMapperImpl",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public abstract class WordMapper {
    public abstract Word toServiceModel(WordEntity entity);
    public abstract WordEntity toEntity(Word serviceModel);
}
