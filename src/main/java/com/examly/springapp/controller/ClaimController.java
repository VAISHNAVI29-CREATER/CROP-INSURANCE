// package com.examly.springapp.controller;
// import com.examly.springapp.entity.Claim;
// import com.examly.springapp.service.ClaimService;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.security.access.prepost.PreAuthorize;
// import org.springframework.web.bind.annotation.*;
// import java.util.List;

// @RestController
// @RequestMapping("/api/claims")
// public class ClaimController {
//     @Autowired
//     private ClaimService claimService;

//     // POST /api/claims/initiate
//     @PostMapping("/initiate")
//     public ResponseEntity<Claim> initiateClaim(@RequestBody Claim claim) {
//         Claim created = claimService.initiateClaim(claim);
//         return new ResponseEntity<>(created, HttpStatus.CREATED);
//     }

//     @GetMapping("/{id}")
//     public ResponseEntity<Claim> getClaimById(@PathVariable Long id) {
//         return ResponseEntity.ok(claimService.getClaimById(id));
//     }

//     @GetMapping("/policy/{policyId}")
//     public ResponseEntity<List<Claim>> getByPolicyId(@PathVariable Long policyId) {
//         return ResponseEntity.ok(claimService.getClaimsByPolicyId(policyId));
//     }

//     @GetMapping
//     public ResponseEntity<List<Claim>> getAllClaims() {
//         return ResponseEntity.ok(claimService.getAllClaims());
//     }

//     // PUT /api/claims/{id}/approve
//     @PutMapping("/{id}/approve")
//     public ResponseEntity<Claim> approveClaim(@PathVariable Long id, @RequestBody Claim claim) {
//         return ResponseEntity.ok(claimService.approveClaim(id, claim));
//     }

//     // PUT /api/claims/{id}/disburse
//     @PutMapping("/{id}/disburse")
//     public ResponseEntity<Claim> disburseClaim(@PathVariable Long id, @RequestBody Claim claim) {
//         return ResponseEntity.ok(claimService.disburseClaim(id, claim));
//     }

//     @DeleteMapping("/{id}")
//     public ResponseEntity<Void> deleteClaim(@PathVariable Long id) {
//         claimService.deleteClaim(id);
//         return ResponseEntity.noContent().build();
//     }
// }
package com.examly.springapp.controller;

import com.examly.springapp.entity.Claim;
import com.examly.springapp.service.ClaimService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/claims")
public class ClaimController {

    @Autowired
    private ClaimService claimService;

    @PostMapping("/initiate")
    @PreAuthorize("hasRole('FARMER')")
    public ResponseEntity<Claim> initiateClaim(@RequestBody Claim claim) {
        Claim created = claimService.initiateClaim(claim);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('FARMER', 'SURVEYOR', 'INSURANCE_OFFICER', 'BANK_OFFICER', 'STATE_OFFICER', 'ADMIN')")
    public ResponseEntity<Claim> getClaimById(@PathVariable Long id) {
        return ResponseEntity.ok(claimService.getClaimById(id));
    }

    @GetMapping("/policy/{policyId}")
    @PreAuthorize("hasAnyRole('FARMER', 'SURVEYOR', 'INSURANCE_OFFICER', 'BANK_OFFICER', 'STATE_OFFICER', 'ADMIN')")
    public ResponseEntity<List<Claim>> getByPolicyId(@PathVariable Long policyId) {
        return ResponseEntity.ok(claimService.getClaimsByPolicyId(policyId));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('INSURANCE_OFFICER', 'STATE_OFFICER', 'ADMIN')")
    public ResponseEntity<List<Claim>> getAllClaims() {
        return ResponseEntity.ok(claimService.getAllClaims());
    }

    @PutMapping("/{id}/approve")
    @PreAuthorize("hasRole('INSURANCE_OFFICER')")
    public ResponseEntity<Claim> approveClaim(
            @PathVariable Long id,
            @RequestBody Claim claim) {
        return ResponseEntity.ok(claimService.approveClaim(id, claim));
    }

    @PutMapping("/{id}/disburse")
    @PreAuthorize("hasRole('BANK_OFFICER')")
    public ResponseEntity<Claim> disburseClaim(
            @PathVariable Long id,
            @RequestBody Claim claim) {
        return ResponseEntity.ok(claimService.disburseClaim(id, claim));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteClaim(@PathVariable Long id) {
        claimService.deleteClaim(id);
        return ResponseEntity.noContent().build();
    }
}