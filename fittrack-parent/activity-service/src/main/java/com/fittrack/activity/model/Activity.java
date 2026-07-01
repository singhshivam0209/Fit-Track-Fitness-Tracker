package com.fittrack.activity.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "activities")
public class Activity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String activityId;

    @Column(nullable = false)
    private String userId;

    private String type; // e.g., "Workout", "Sleep", "Hydration"

    private String category; // e.g., "Cardio", "Strength"

    private Integer durationMinutes;

    private Integer caloriesBurned;

    private boolean bookmarked; // For flagging important logs
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;

    private LocalDateTime createdAt = LocalDateTime.now();
}