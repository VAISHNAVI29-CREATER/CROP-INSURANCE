package com.examly.springapp.repository;

import com.examly.springapp.entity.Policy;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PolicyRepository extends JpaRepository<Policy, Long> {
    List<Policy> findByFarmerId(Long farmerId);
    List<Policy> findByStatus(Policy.PolicyStatus status);
}
