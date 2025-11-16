package com.wellness.profiles.facade;

import com.wellness.profiles.converter.GoalsDtotoGoalsEntity;
import com.wellness.profiles.converter.GoalsEntitytoGoalsDto;
import com.wellness.profiles.dto.GoalsDTO;
import com.wellness.profiles.entity.GoalsEntity;
import com.wellness.profiles.service.GoalsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Component
@RequiredArgsConstructor
public class GoalsFacade {

    private final GoalsDtotoGoalsEntity toEntity;
    private final GoalsEntitytoGoalsDto toDTO;
    private final GoalsService goalsService;

    public GoalsDTO create(GoalsDTO goalsDTO){
            GoalsEntity saved = goalsService.create(toEntity.convert(goalsDTO));
            return toDTO.convert(saved);
    }
    public GoalsDTO getById(UUID id){
        return toDTO.convert(goalsService.getById(id));
    }
    public List<GoalsDTO> getAll(){
        return goalsService.getAll().stream().map(toDTO::convert).collect(Collectors.toList());
    }
    public GoalsDTO update(UUID id, GoalsDTO goalsDTO){
        GoalsEntity entity=toEntity.convert(goalsDTO);
        entity.setId(id);
        GoalsEntity updated = goalsService.update(id,entity);
        return toDTO.convert(updated);
    }
    public void delete(UUID id) {
        goalsService.delete(id);
    }
}
