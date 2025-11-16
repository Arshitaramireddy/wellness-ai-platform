package com.wellness.profiles.service;

import com.wellness.profiles.entity.ProfileEntity;
import com.wellness.profiles.repository.ProfileRepository;
import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProfileService implements CrudService<ProfileEntity, UUID> {

    private final ProfileRepository profileRepository;

    @Override
    public ProfileEntity create(ProfileEntity profileEntity) {
        if (profileEntity == null || profileEntity.getUserId() == null) {
            throw new IllegalArgumentException("Profile or userId must not be null");
        }
        if (profileRepository.existsByUserId(profileEntity.getUserId())) {
            throw new EntityExistsException(
                    "Profile already exists for userId " + profileEntity.getUserId());
        }
        ProfileEntity saved = profileRepository.save(profileEntity);
        log.info("Created profile for user {}", profileEntity.getUserId());
        return saved;
    }

    @Override
    public ProfileEntity getById(UUID userId) {
        return profileRepository.findByUserId(userId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Profile not found for userId " + userId));
    }

    @Override
    public List<ProfileEntity> getAll() {
        return profileRepository.findAll();
    }

    @Override
    public ProfileEntity update(UUID userId, ProfileEntity updatedProfile) {
        ProfileEntity existing = getById(userId);
        updatedProfile.setId(existing.getId());
        updatedProfile.setUserId(userId);
        if (updatedProfile.getCreatedAt() == null) {
            updatedProfile.setCreatedAt(existing.getCreatedAt());
        }
        if (updatedProfile.getUpdatedAt() == null) {
            updatedProfile.setUpdatedAt(LocalDateTime.now());
        }
        ProfileEntity saved = profileRepository.save(updatedProfile);
        log.info("Updated profile for user {}", userId);
        return saved;
    }

    @Override
    public void delete(UUID userId) {
        if (!profileRepository.existsByUserId(userId)) {
            throw new EntityNotFoundException("Profile not found for userId " + userId);
        }
        profileRepository.deleteByUserId(userId);
        log.info("Deleted profile for user {}", userId);
    }
}
