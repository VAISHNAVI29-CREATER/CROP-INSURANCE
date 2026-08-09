package com.examly.springapp.service;

import com.examly.springapp.entity.Policy;
import java.util.List;

public interface PolicyService {
    Policy enrollPolicy(Policy policy);
    Policy getPolicyById(Long id);
    List<Policy> getPoliciesByFarmerId(Long farmerId);
    List<Policy> getAllPolicies();
    Policy updatePolicy(Long id, Policy policy);
    void deletePolicy(Long id);
}
