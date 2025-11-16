package com.wellness.profiles.facade;

import com.wellness.profiles.converter.ProfileDtoToProfileEntity;
import com.wellness.profiles.converter.ProfileEntityToProfileDto;
import com.wellness.profiles.dto.ProfileDTO;
import com.wellness.profiles.entity.ProfileEntity;
import com.wellness.profiles.service.ProfileService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Component
@RequiredArgsConstructor
public class ProfileFacade {

    private final ProfileDtoToProfileEntity toEntity;
    private final ProfileEntityToProfileDto toDto;
    private final ProfileService profileService;

    public ProfileDTO create(ProfileDTO profileDTO) {
        ProfileEntity saved = profileService.create(toEntity.convert(profileDTO));
        return toDto.convert(saved);
    }

    public ProfileDTO getByUserId(UUID userId) {
        return toDto.convert(profileService.getById(userId));
    }

    public List<ProfileDTO> getAll() {
        return profileService.getAll().stream().map(toDto::convert).collect(Collectors.toList());
    }

    public ProfileDTO update(UUID userId, ProfileDTO profileDTO) {
        ProfileEntity entity = toEntity.convert(profileDTO);
        entity.setUserId(userId);
        ProfileEntity updated = profileService.update(userId, entity);
        return toDto.convert(updated);
    }

    public void delete(UUID userId) {
        profileService.delete(userId);
    }
}
