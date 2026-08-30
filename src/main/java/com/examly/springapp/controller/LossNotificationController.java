package com.examly.springapp.controller;

import com.examly.springapp.entity.LossNotification;
import com.examly.springapp.service.LossNotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loss-notifications")
public class LossNotificationController {

    @Autowired
    private LossNotificationService lossNotificationService;

    @PostMapping
    @PreAuthorize("hasRole('FARMER')")
    public ResponseEntity<LossNotification> fileNotification(
            @RequestBody LossNotification notification) {

        LossNotification created =
                lossNotificationService.fileNotification(notification);

        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('FARMER', 'SURVEYOR', 'INSURANCE_OFFICER', 'STATE_OFFICER', 'ADMIN')")
    public ResponseEntity<LossNotification> getNotificationById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                lossNotificationService.getNotificationById(id));
    }

    @GetMapping("/policy/{policyId}")
    @PreAuthorize("hasAnyRole('FARMER', 'SURVEYOR', 'INSURANCE_OFFICER', 'STATE_OFFICER', 'ADMIN')")
    public ResponseEntity<List<LossNotification>> getByPolicyId(
            @PathVariable Long policyId) {

        return ResponseEntity.ok(
                lossNotificationService.getNotificationsByPolicyId(policyId));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('SURVEYOR', 'INSURANCE_OFFICER', 'STATE_OFFICER', 'ADMIN')")
    public ResponseEntity<List<LossNotification>> getAllNotifications() {

        return ResponseEntity.ok(
                lossNotificationService.getAllNotifications());
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SURVEYOR', 'INSURANCE_OFFICER', 'ADMIN')")
    public ResponseEntity<LossNotification> updateNotification(
            @PathVariable Long id,
            @RequestBody LossNotification notification) {

        return ResponseEntity.ok(
                lossNotificationService.updateNotification(id, notification));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteNotification(
            @PathVariable Long id) {

        lossNotificationService.deleteNotification(id);
        return ResponseEntity.noContent().build();
    }
}