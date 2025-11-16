package com.wellness.profiles.service;

import com.wellness.profiles.entity.GoalsEntity;
import com.wellness.profiles.repository.GoalsRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class GoalsService extends AbstractCrudService<GoalsEntity,UUID> {
    private final GoalsRepository goalsRepository;
    public GoalsService(GoalsRepository goalsRepository) {
        super(goalsRepository);
        this.goalsRepository = goalsRepository;
    }

}
