package com.wellness.profiles.repository;


import com.wellness.profiles.entity.GoalsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface GoalsRepository extends JpaRepository<GoalsEntity, UUID> {
}
