package com.linguacards.app.controller.mapper;

import com.linguacards.app.controller.dto.CardDto;
import com.linguacards.app.service.models.Card;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public abstract class CardControllerMapper {
    public abstract CardDto toDto(Card card);
}
