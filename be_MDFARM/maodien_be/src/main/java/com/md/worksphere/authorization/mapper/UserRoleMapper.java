package com.md.worksphere.authorization.mapper;

import com.md.worksphere.authorization.domain.UserRole;
import com.md.worksphere.authorization.dto.response.UserRoleAssignmentResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = RoleMapper.class)
public interface UserRoleMapper {

    @Mapping(target = "role", source = "role", qualifiedByName = "toSimpleResponse")
    UserRoleAssignmentResponse toResponse(UserRole entity);
}
