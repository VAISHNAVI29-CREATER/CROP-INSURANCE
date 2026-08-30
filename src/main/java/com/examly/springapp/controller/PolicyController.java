package com.examly.springapp.controller;

import com.examly.springapp.entity.Policy;
import com.examly.springapp.service.PolicyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/policies")
public class PolicyController {

    @Autowired
    private PolicyService policyService;

    @PostMapping("/enroll")
    @PreAuthorize("hasRole('FARMER')")
    public ResponseEntity<Policy> enrollPolicy(@RequestBody Policy policy) {
        Policy created = policyService.enrollPolicy(policy);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('FARMER', 'BANK_OFFICER', 'INSURANCE_OFFICER', 'STATE_OFFICER', 'ADMIN')")
    public ResponseEntity<Policy> getPolicyById(@PathVariable Long id) {
        return ResponseEntity.ok(policyService.getPolicyById(id));
    }

    @GetMapping("/farmer/{id}")
    @PreAuthorize("hasAnyRole('FARMER', 'BANK_OFFICER', 'INSURANCE_OFFICER', 'STATE_OFFICER', 'ADMIN')")
    public ResponseEntity<List<Policy>> getPoliciesByFarmerId(@PathVariable Long id) {
        return ResponseEntity.ok(policyService.getPoliciesByFarmerId(id));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('BANK_OFFICER', 'INSURANCE_OFFICER', 'STATE_OFFICER', 'ADMIN')")
    public ResponseEntity<List<Policy>> getAllPolicies() {
        return ResponseEntity.ok(policyService.getAllPolicies());
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('INSURANCE_OFFICER', 'ADMIN')")
    public ResponseEntity<Policy> updatePolicy(
            @PathVariable Long id,
            @RequestBody Policy policy) {
        return ResponseEntity.ok(policyService.updatePolicy(id, policy));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deletePolicy(@PathVariable Long id) {
        policyService.deletePolicy(id);
        return ResponseEntity.noContent().build();
    }
}