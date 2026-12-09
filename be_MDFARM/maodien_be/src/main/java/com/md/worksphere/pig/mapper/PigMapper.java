package com.md.worksphere.pig.mapper;

import com.md.worksphere.pig.domain.Pig;
import com.md.worksphere.pig.dto.response.PigResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PigMapper {

    @Mapping(target = "type", expression = "java(pig.getType() != null ? pig.getType().name() : null)")
    @Mapping(target = "status", expression = "java(pig.getStatus() != null ? pig.getStatus().name() : null)")
    @Mapping(target = "breedName", ignore = true)
    @Mapping(target = "currentWeight", ignore = true)
    PigResponse toResponse(Pig pig);
}
