package com.examly.springapp.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "policies")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Policy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "farmer_id", nullable = false)
    private Long farmerId;

    @Column(name = "crop_name", nullable = false)
    private String cropName;

    @Enumerated(EnumType.STRING)
    private Season season;

    @Column(name = "sown_area_ha")
    private BigDecimal sownAreaHa;

    @Column(name = "bank_account_no")
    private String bankAccountNo;

    @Column(name = "sum_insured")
    private BigDecimal sumInsured;

    @Column(name = "premium_farmer")
    private BigDecimal premiumFarmer;

    @Column(name = "premium_state")
    private BigDecimal premiumState;

    @Column(name = "premium_centre")
    private BigDecimal premiumCentre;

    @Enumerated(EnumType.STRING)
    private PolicyStatus status;

    @Column(name = "enrollment_date")
    private LocalDate enrollmentDate;

    public enum Season {
        KHARIF, RABI, ZAID
    }

    public enum PolicyStatus {
        ENROLLED, ACTIVE, CLAIM_FILED, SETTLED, LAPSED
    }
}
