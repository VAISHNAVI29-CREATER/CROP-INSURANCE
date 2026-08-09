package com.examly.springapp.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "survey_assignments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SurveyAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "notification_id", nullable = false)
    private Long notificationId;

    @Column(name = "surveyor_id", nullable = false)
    private Long surveyorId;

    @Column(name = "assigned_date")
    private LocalDate assignedDate;

    @Column(name = "survey_date")
    private LocalDate surveyDate;

    @Column(name = "yield_assessed_kg_ha")
    private BigDecimal yieldAssessedKgHa;

    @Column(name = "loss_assessed_percentage")
    private BigDecimal lossAssessedPercentage;

    @Lob
    @Column(name = "survey_photos")
    private String surveyPhotos; // JSON string

    @Enumerated(EnumType.STRING)
    private AssignmentStatus status;

    public enum AssignmentStatus {
        ASSIGNED, IN_PROGRESS, SUBMITTED, VERIFIED
    }
}
