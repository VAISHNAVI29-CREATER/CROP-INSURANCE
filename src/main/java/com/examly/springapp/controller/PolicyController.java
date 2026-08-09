package com.examly.springapp.controller;

import com.examly.springapp.entity.Policy;
import com.examly.springapp.service.PolicyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/policies")
public class PolicyController {

    @Autowired
    private PolicyService policyService;

    // POST /api/policies/enroll
    @PostMapping("/enroll")
    public ResponseEntity<Policy> enrollPolicy(@RequestBody Policy policy) {
        Policy created = policyService.enrollPolicy(policy);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    // GET /api/policies/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Policy> getPolicyById(@PathVariable Long id) {
        return ResponseEntity.ok(policyService.getPolicyById(id));
    }

    // GET /api/policies/farmer/{id}
    @GetMapping("/farmer/{id}")
    public ResponseEntity<List<Policy>> getPoliciesByFarmerId(@PathVariable Long id) {
        return ResponseEntity.ok(policyService.getPoliciesByFarmerId(id));
    }

    @GetMapping
    public ResponseEntity<List<Policy>> getAllPolicies() {
        return ResponseEntity.ok(policyService.getAllPolicies());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Policy> updatePolicy(@PathVariable Long id, @RequestBody Policy policy) {
        return ResponseEntity.ok(policyService.updatePolicy(id, policy));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePolicy(@PathVariable Long id) {
        policyService.deletePolicy(id);
        return ResponseEntity.noContent().build();
    }
}
