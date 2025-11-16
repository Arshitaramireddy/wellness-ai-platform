package com.wellness.profiles.converter;

import com.wellness.profiles.dto.ProfileDTO;
import com.wellness.profiles.entity.ProfileEntity;
import org.springframework.stereotype.Component;

@Component
public class ProfileEntityToProfileDto implements Converter<ProfileEntity, ProfileDTO> {

    @Override
    public ProfileDTO convert(ProfileEntity source) {
        if (source == null) {
            return null;
        }
        return ProfileDTO.builder()
                .id(source.getId())
                .userId(source.getUserId())
                .gender(source.getGender())
                .pronouns(source.getPronouns())
                .heightCm(source.getHeightCm())
                .weightKg(source.getWeightKg())
                .activityLevel(source.getActivityLevel())
                .birthDate(source.getBirthDate())
                .createdAt(source.getCreatedAt())
                .updatedAt(source.getUpdatedAt())
                .build();
    }
}
