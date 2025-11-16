package com.wellness.profiles.converter;

import com.wellness.profiles.dto.ProfileDTO;
import com.wellness.profiles.entity.ProfileEntity;
import org.springframework.stereotype.Component;

@Component
public class ProfileDtoToProfileEntity implements Converter<ProfileDTO, ProfileEntity> {

    @Override
    public ProfileEntity convert(ProfileDTO source) {
        if (source == null) {
            return null;
        }
        ProfileEntity.ProfileEntityBuilder<?, ?> builder = ProfileEntity.builder();
        if (source.getId() != null) {
            builder.id(source.getId());
        }
        builder.userId(source.getUserId());
        builder.gender(source.getGender());
        builder.pronouns(source.getPronouns());
        builder.heightCm(source.getHeightCm());
        builder.weightKg(source.getWeightKg());
        builder.activityLevel(source.getActivityLevel());
        builder.birthDate(source.getBirthDate());
        builder.createdAt(source.getCreatedAt());
        builder.updatedAt(source.getUpdatedAt());
        return builder.build();
    }
}
