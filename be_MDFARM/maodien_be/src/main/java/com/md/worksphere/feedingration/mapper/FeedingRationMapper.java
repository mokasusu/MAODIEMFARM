package com.md.worksphere.feedingration.mapper;

import com.md.worksphere.feedingration.domain.FeedingRation;
import com.md.worksphere.feedingration.dto.request.CreateFeedingRationRequest;
import com.md.worksphere.feedingration.dto.request.UpdateFeedingRationRequest;
import com.md.worksphere.feedingration.dto.response.FeedingRationResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface FeedingRationMapper {

    FeedingRation toEntity(CreateFeedingRationRequest request);

    FeedingRationResponse toResponse(FeedingRation feedingRation);

    void updateEntityFromRequest(UpdateFeedingRationRequest request, @MappingTarget FeedingRation feedingRation);
}
