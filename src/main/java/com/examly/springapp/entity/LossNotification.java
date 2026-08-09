package com.examly.springapp.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "loss_notifications")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LossNotification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "policy_id", nullable = false)
    private Long policyId;

    @Enumerated(EnumType.STRING)
    @Column(name = "loss_type")
    private LossType lossType;

    @Column(name = "affected_area_ha")
    private BigDecimal affectedAreaHa;

    @Column(name = "loss_percentage_estimate")
    private BigDecimal lossPercentageEstimate;

    @Column(name = "notification_date")
    private LocalDateTime notificationDate;

    @Column(name = "geo_lat")
    private BigDecimal geoLat;

    @Column(name = "geo_lng")
    private BigDecimal geoLng;

    @Lob
    @Column(name = "photo_urls")
    private String photoUrls; // stored as JSON string

    @Enumerated(EnumType.STRING)
    private NotificationStatus status;

    @PrePersist
    protected void onCreate() {
        this.notificationDate = LocalDateTime.now();
    }

    public enum LossType {
        DROUGHT, FLOOD, PEST, HAILSTORM, FIRE, OTHER
    }

    public enum NotificationStatus {
        SUBMITTED, SURVEYOR_ASSIGNED, SURVEYED, PROCESSED
    }
}
