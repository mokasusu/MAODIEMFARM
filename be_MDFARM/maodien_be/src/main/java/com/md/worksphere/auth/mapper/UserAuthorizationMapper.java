package com.md.worksphere.auth.mapper;

import com.md.worksphere.authorization.domain.Permission;
import com.md.worksphere.authorization.domain.Role;
import com.md.worksphere.user.domain.User;
import com.md.worksphere.user.dto.response.UserWithAuthorizationResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface UserAuthorizationMapper {

    @Mapping(target = "roles", expression = "java(rolesToStringList(roles))")
    @Mapping(target = "permissions", expression = "java(permissionsToStringList(permissions))")
    @Mapping(target = "isActive", source = "user.isEnabled")
    UserWithAuthorizationResponse toUserWithAuthorizationResponse(User user, List<Role> roles, List<Permission> permissions);

    default List<String> rolesToStringList(List<Role> roles) {
        return roles.stream().map(Role::getCode).collect(Collectors.toList());
    }

    default List<String> permissionsToStringList(List<Permission> permissions) {
        return permissions.stream().map(Permission::getCode).collect(Collectors.toList());
    }
}
