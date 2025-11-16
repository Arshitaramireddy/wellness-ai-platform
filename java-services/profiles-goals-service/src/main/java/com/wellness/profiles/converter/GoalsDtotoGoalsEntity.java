package com.wellness.profiles.converter;

import com.wellness.profiles.dto.GoalsDTO;
import com.wellness.profiles.entity.GoalsEntity;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class GoalsDtotoGoalsEntity implements Converter<GoalsDTO, GoalsEntity> {
    @Override
    public GoalsEntity convert(GoalsDTO dto) {
        if(dto==null){
            return null;
        }
        GoalsEntity.GoalsEntityBuilder<?,?> builder = GoalsEntity.builder();
        if(dto.getId()!=null){
            builder.id(dto.getId());
        }
        if(dto.getUserId()!=null){
            builder.userId(dto.getUserId());
        }
        builder.goalType(dto.getGoalType());
        builder.description(dto.getDescription());
        builder.targetValue(dto.getTargetValue());
        builder.currentValue(dto.getCurrentValue());
        builder.unit(dto.getUnit());
        builder.startDate(dto.getStartDate());
        builder.endDate(dto.getEndDate());
        builder.status(dto.getStatus());
        builder.createdAt(dto.getCreatedAt());
        return builder.build();
    }

}
