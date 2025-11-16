package com.wellness.profiles.service;

import com.wellness.profiles.entity.GoalsEntity;
import com.wellness.profiles.repository.GoalsRepository;
import java.util.UUID;

public class GoalsService extends AbstractCrudService<GoalsEntity,UUID> {
    private final GoalsRepository goalsRepository;


}
