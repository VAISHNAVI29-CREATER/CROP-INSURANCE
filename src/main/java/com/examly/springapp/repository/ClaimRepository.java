package com.examly.springapp.repository;

import com.examly.springapp.entity.Claim;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ClaimRepository extends JpaRepository<Claim, Long> {
    List<Claim> findByPolicyId(Long policyId);
    Optional<Claim> findBySurveyId(Long surveyId);
    List<Claim> findByStatus(Claim.ClaimStatus status);
}
