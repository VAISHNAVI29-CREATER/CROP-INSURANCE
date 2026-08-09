package com.examly.springapp.service;

import com.examly.springapp.entity.Claim;
import java.util.List;

public interface ClaimService {
    Claim initiateClaim(Claim claim);
    Claim getClaimById(Long id);
    List<Claim> getClaimsByPolicyId(Long policyId);
    List<Claim> getAllClaims();
    Claim approveClaim(Long id, Claim claim);
    Claim disburseClaim(Long id, Claim claim);
    void deleteClaim(Long id);
}
