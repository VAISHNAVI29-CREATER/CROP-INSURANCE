package com.examly.springapp.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "claims")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Claim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "policy_id", nullable = false)
    private Long policyId;

    @Column(name = "survey_id", nullable = false)
    private Long surveyId;

    @Column(name = "claimed_amount")
    private BigDecimal claimedAmount;

    @Column(name = "approved_amount")
    private BigDecimal approvedAmount;

    @Column(name = "dbt_utr")
    private String dbtUtr;

    @Column(name = "disbursed_date")
    private LocalDate disbursedDate;

    @Enumerated(EnumType.STRING)
    private ClaimStatus status;

    public enum ClaimStatus {
        INITIATED, UNDER_REVIEW, APPROVED, REJECTED, PAID
    }
}
