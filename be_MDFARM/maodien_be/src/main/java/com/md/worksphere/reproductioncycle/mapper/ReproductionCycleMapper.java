package com.md.worksphere.reproductioncycle.mapper;

import com.md.worksphere.reproductioncycle.domain.ReproductionCycle;
import com.md.worksphere.reproductioncycle.dto.response.ReproductionCycleResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ReproductionCycleMapper {

    ReproductionCycleResponse toResponse(ReproductionCycle reproductionCycle);
}
