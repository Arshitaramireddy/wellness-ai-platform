package com.wellness.profiles.converter;

import com.wellness.profiles.dto.GoalsDTO;
import com.wellness.profiles.entity.GoalsEntity;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class GoalsEntitytoGoalsDto implements Converter<GoalsEntity, GoalsDTO> {
    @Override
    public GoalsDTO convert(GoalsEntity source) {
        if(source==null){return null;}
        return GoalsDTO.builder()
                .id(source.getId()!=null ? source.getId() : null)
                .userId(source.getUserId()!=null ? source.getUserId(): null)
                .goalType(source.getGoalType())
                .Description(source.getDescription())
                .targetValue(source.getTargetValue())
                .currentValue(source.getCurrentValue())
                .unit(source.getUnit())
                .startDate(source.getStartDate())
                .endDate(source.getEndDate())
                .status(source.getStatus())
                .createdAt(source.getCreatedAt())
                .build();
    }

}
