package com.md.worksphere.user.service;

import com.md.worksphere.auth.security.UserPrincipal;
import com.md.worksphere.shared.audit.annotation.AuditAction;
import com.md.worksphere.shared.audit.domain.ActionType;
import com.md.worksphere.shared.audit.util.AuditContext;
import com.md.worksphere.shared.config.CacheConfig;
import com.md.worksphere.shared.exception.UserNotFoundException;
import com.md.worksphere.shared.exception.ValidationException;
import com.md.worksphere.user.domain.User;
import com.md.worksphere.user.dto.request.ChangePasswordRequest;
import com.md.worksphere.user.dto.request.UpdateProfileRequest;
import com.md.worksphere.user.dto.response.UserResponse;
import com.md.worksphere.user.mapper.UserMapper;
import com.md.worksphere.user.mapper.UserUpdateMapper;
import com.md.worksphere.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final UserUpdateMapper userUpdateMapper;

    public UserResponse getCurrentUser(UserPrincipal userPrincipal) {
        User user = userRepository.findActiveById(userPrincipal.getId())
                .orElseThrow(() -> UserNotFoundException.byId(userPrincipal.getId().toString()));
        return userMapper.toUserResponse(user);
    }

    @Cacheable(value = CacheConfig.USER_CACHE, key = "#userId.toString()")
    public UserResponse getUserById(UUID userId) {
        User user = userRepository.findActiveById(userId)
                .orElseThrow(() -> UserNotFoundException.byId(userId.toString()));
        return userMapper.toUserResponse(user);
    }

    public List<UserResponse> getAllActiveUsers() {
        return userRepository.findAllActive()
                .stream()
                .map(userMapper::toUserResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    @Caching(evict = {
        @CacheEvict(value = CacheConfig.USER_CACHE, key = "#userPrincipal.id.toString()"),
        @CacheEvict(value = CacheConfig.USER_BY_EMAIL_CACHE, allEntries = true)
    })
    @AuditAction(type = ActionType.UPDATE, entity = "USER", actionCode = "UPDATE_PROFILE")
    public UserResponse updateProfile(UserPrincipal userPrincipal, UpdateProfileRequest request) {
        User user = userRepository.findActiveById(userPrincipal.getId())
                .orElseThrow(() -> UserNotFoundException.byId(userPrincipal.getId().toString()));

        AuditContext.snapshot(user);

        userUpdateMapper.updateUserFromRequest(request, user);
        user.setUpdatedBy(userPrincipal.getId());
        User userAfter = userRepository.save(user);

        AuditContext.registerUpdated(userAfter);

        return userMapper.toUserResponse(userAfter);
    }

    @Transactional
    @CacheEvict(value = CacheConfig.USER_CACHE, key = "#userPrincipal.id.toString()")
    public void changePassword(UserPrincipal userPrincipal, ChangePasswordRequest request) {
        User user = userRepository.findActiveById(userPrincipal.getId())
                .orElseThrow(() -> UserNotFoundException.byId(userPrincipal.getId().toString()));

        if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPassword())) {
            throw ValidationException.passwordMismatch();
        }

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        user.setUpdatedBy(userPrincipal.getId());
        userRepository.save(user);
    }

    @Transactional
    @CacheEvict(value = CacheConfig.USER_CACHE, key = "#userPrincipal.id.toString()")
    public void deactivateAccount(UserPrincipal userPrincipal) {
        User user = userRepository.findActiveById(userPrincipal.getId())
                .orElseThrow(() -> UserNotFoundException.byId(userPrincipal.getId().toString()));

        user.setIsEnabled(false);
        user.setUpdatedBy(userPrincipal.getId());
        userRepository.save(user);
    }

    // Soft Delete Methods
    @Transactional
    @Caching(evict = {
        @CacheEvict(value = CacheConfig.USER_CACHE, key = "#userId.toString()"),
        @CacheEvict(value = CacheConfig.USER_ROLES_CACHE, key = "#userId.toString()"),
        @CacheEvict(value = CacheConfig.USER_PERMISSIONS_CACHE, key = "#userId.toString()")
    })
    @AuditAction(type = ActionType.DELETE, entity = "USER")
    public void softDeleteUser(UUID userId, UUID deletedBy) {
        User user = userRepository.findActiveById(userId)
                .orElseThrow(() -> UserNotFoundException.byId(userId.toString()));

        AuditContext.registerDeleted(user);

        user.setIsDeleted(true);
        user.setDeletedAt(Instant.now());
        user.setDeletedBy(deletedBy);
        user.setUpdatedBy(deletedBy);

        userRepository.save(user);
    }

    @Transactional
    public void softDeleteCurrentUser(UserPrincipal userPrincipal) {
        softDeleteUser(userPrincipal.getId(), userPrincipal.getId());
    }

    @Transactional
    @Caching(evict = {
        @CacheEvict(value = CacheConfig.USER_CACHE, key = "#userId.toString()"),
        @CacheEvict(value = CacheConfig.USER_ROLES_CACHE, key = "#userId.toString()"),
        @CacheEvict(value = CacheConfig.USER_PERMISSIONS_CACHE, key = "#userId.toString()")
    })
    public UserResponse restoreUser(UUID userId, UUID restoredBy) {
        User user = userRepository.findDeletedById(userId)
                .orElseThrow(() -> new ValidationException("User not found or not deleted"));

        user.setIsDeleted(false);
        user.setDeletedAt(null);
        user.setDeletedBy(null);
        user.setUpdatedBy(restoredBy);

        User restoredUser = userRepository.save(user);
        return userMapper.toUserResponse(restoredUser);
    }

    @Transactional
    @CacheEvict(value = CacheConfig.USER_CACHE, key = "#userId.toString()")
    public void permanentDeleteUser(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> UserNotFoundException.byId(userId.toString()));

        userRepository.delete(user);
    }
}
