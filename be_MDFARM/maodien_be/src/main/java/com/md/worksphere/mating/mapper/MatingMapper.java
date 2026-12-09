package com.md.worksphere.mating.mapper;

import com.md.worksphere.mating.domain.Mating;
import com.md.worksphere.mating.dto.response.MatingResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface MatingMapper {

    @Mapping(target = "sowPigEarTag", ignore = true)
    @Mapping(target = "sowBreed", ignore = true)
    @Mapping(target = "boarBreed", ignore = true)
    MatingResponse toResponse(Mating mating);
}
