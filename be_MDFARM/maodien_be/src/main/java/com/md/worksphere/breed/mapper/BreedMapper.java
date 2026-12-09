package com.md.worksphere.breed.mapper;

import com.md.worksphere.breed.domain.Breed;
import com.md.worksphere.breed.dto.response.BreedResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface BreedMapper {

    BreedResponse toResponse(Breed breed);
}
