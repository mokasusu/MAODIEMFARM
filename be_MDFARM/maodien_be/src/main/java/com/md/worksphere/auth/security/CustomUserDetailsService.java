package com.md.worksphere.auth.security;

import com.md.worksphere.authorization.domain.Permission;
import com.md.worksphere.authorization.domain.Role;
import com.md.worksphere.authorization.service.AuthorizationService;
import com.md.worksphere.shared.exception.UserNotFoundException;
import com.md.worksphere.user.domain.User;
import com.md.worksphere.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;
    private final AuthorizationService authorizationService;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findActiveByEmailAndEnabled(email)
                .orElseThrow(() -> UserNotFoundException.byEmail(email));

        List<Role> userRoles = authorizationService.getUserRoles(user.getId());
        List<Permission> userPermissions = authorizationService.getUserPermissions(user.getId());

        return UserPrincipal.create(user, userRoles, userPermissions);
    }
}
