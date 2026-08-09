package com.examly.springapp.service.impl;

import com.examly.springapp.entity.Claim;
import com.examly.springapp.exception.DuplicateClaimException;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.repository.ClaimRepository;
import com.examly.springapp.service.ClaimService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ClaimServiceImpl implements ClaimService {

    @Autowired
    private ClaimRepository claimRepository;

    @Override
    public Claim initiateClaim(Claim claim) {
        // Prevent duplicate claims tied to the same survey (per FR14 / Appendix E)
        Optional<Claim> existing = claimRepository.findBySurveyId(claim.getSurveyId());
        if (existing.isPresent()) {
            throw new DuplicateClaimException(
                    "A claim already exists for survey id: " + claim.getSurveyId());
        }

        claim.setStatus(Claim.ClaimStatus.INITIATED);
        return claimRepository.save(claim);
    }

    @Override
    public Claim getClaimById(Long id) {
        return claimRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Claim not found with id: " + id));
    }

    @Override
    public List<Claim> getClaimsByPolicyId(Long policyId) {
        return claimRepository.findByPolicyId(policyId);
    }

    @Override
    public List<Claim> getAllClaims() {
        return claimRepository.findAll();
    }

    @Override
    public Claim approveClaim(Long id, Claim claim) {
        Claim existing = getClaimById(id);
        existing.setApprovedAmount(claim.getApprovedAmount());
        existing.setStatus(Claim.ClaimStatus.APPROVED);
        return claimRepository.save(existing);
    }

    @Override
    public Claim disburseClaim(Long id, Claim claim) {
        Claim existing = getClaimById(id);
        existing.setDbtUtr(claim.getDbtUtr());
        existing.setDisbursedDate(LocalDate.now());
        existing.setStatus(Claim.ClaimStatus.PAID);
        return claimRepository.save(existing);
    }

    @Override
    public void deleteClaim(Long id) {
        Claim existing = getClaimById(id);
        claimRepository.delete(existing);
    }
}
