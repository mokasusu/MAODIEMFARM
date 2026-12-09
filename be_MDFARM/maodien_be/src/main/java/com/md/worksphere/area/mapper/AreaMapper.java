package com.md.worksphere.area.mapper;

import com.md.worksphere.area.domain.Area;
import com.md.worksphere.area.dto.request.CreateAreaRequest;
import com.md.worksphere.area.dto.request.UpdateAreaRequest;
import com.md.worksphere.area.dto.response.AreaResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface AreaMapper {

    Area toEntity(CreateAreaRequest request);

    AreaResponse toResponse(Area area);

    void updateEntityFromRequest(UpdateAreaRequest request, @MappingTarget Area area);
}
