package com.md.worksphere.pigletherd.mapper;

import com.md.worksphere.pigletherd.domain.PigletHerdGrowth;
import com.md.worksphere.pigletherd.dto.response.PigletHerdGrowthResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PigletHerdGrowthMapper {

    PigletHerdGrowthResponse toResponse(PigletHerdGrowth growth);
}
