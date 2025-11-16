package com.wellness.profiles.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name="goals")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode()
@SuperBuilder(toBuilder = true)

public class GoalsEntity extends Model implements Serializable {
    @Column(name = "user_id",nullable = false)
    private UUID userId;
    @Column(name = "goal_type", nullable = false)
    private String goalType;

    @Column(name = "description")
    private String description;

    @Column(name = "target_value")
    private Integer targetValue;

    @Column(name = "current_value")
    private Integer currentValue;

    @Column(name = "unit")
    private String unit;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(name = "status")
    private String status;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }


}
