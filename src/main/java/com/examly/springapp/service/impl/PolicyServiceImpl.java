package com.examly.springapp.service.impl;

import com.examly.springapp.entity.Policy;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.repository.PolicyRepository;
import com.examly.springapp.service.PolicyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class PolicyServiceImpl implements PolicyService {

    @Autowired
    private PolicyRepository policyRepository;

    @Override
    public Policy enrollPolicy(Policy policy) {
        if (policy.getSownAreaHa() == null || policy.getSownAreaHa().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Insured area must be positive");
        }
        if (policy.getSumInsured() == null || policy.getSumInsured().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Premium must be positive");
        }

        policy.setEnrollmentDate(LocalDate.now());
        policy.setStatus(Policy.PolicyStatus.ENROLLED);

        return policyRepository.save(policy);
    }

    @Override
    public Policy getPolicyById(Long id) {
        return policyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Policy not found with id: " + id));
    }

    @Override
    public List<Policy> getPoliciesByFarmerId(Long farmerId) {
        return policyRepository.findByFarmerId(farmerId);
    }

    @Override
    public List<Policy> getAllPolicies() {
        return policyRepository.findAll();
    }

    @Override
    public Policy updatePolicy(Long id, Policy policy) {
        Policy existing = getPolicyById(id);

        existing.setCropName(policy.getCropName());
        existing.setSeason(policy.getSeason());
        existing.setSownAreaHa(policy.getSownAreaHa());
        existing.setBankAccountNo(policy.getBankAccountNo());
        existing.setSumInsured(policy.getSumInsured());
        existing.setPremiumFarmer(policy.getPremiumFarmer());
        existing.setPremiumState(policy.getPremiumState());
        existing.setPremiumCentre(policy.getPremiumCentre());
        existing.setStatus(policy.getStatus());

        return policyRepository.save(existing);
    }

    @Override
    public void deletePolicy(Long id) {
        Policy existing = getPolicyById(id);
        policyRepository.delete(existing);
    }
}
