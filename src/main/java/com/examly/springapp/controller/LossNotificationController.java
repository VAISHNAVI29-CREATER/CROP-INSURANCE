package com.examly.springapp.controller;

import com.examly.springapp.entity.LossNotification;
import com.examly.springapp.service.LossNotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loss-notifications")
public class LossNotificationController {

    @Autowired
    private LossNotificationService lossNotificationService;

    // POST /api/loss-notifications
    @PostMapping
    public ResponseEntity<LossNotification> fileNotification(@RequestBody LossNotification notification) {
        LossNotification created = lossNotificationService.fileNotification(notification);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    // GET /api/loss-notifications/{id}
    @GetMapping("/{id}")
    public ResponseEntity<LossNotification> getNotificationById(@PathVariable Long id) {
        return ResponseEntity.ok(lossNotificationService.getNotificationById(id));
    }

    @GetMapping("/policy/{policyId}")
    public ResponseEntity<List<LossNotification>> getByPolicyId(@PathVariable Long policyId) {
        return ResponseEntity.ok(lossNotificationService.getNotificationsByPolicyId(policyId));
    }

    @GetMapping
    public ResponseEntity<List<LossNotification>> getAllNotifications() {
        return ResponseEntity.ok(lossNotificationService.getAllNotifications());
    }

    @PutMapping("/{id}")
    public ResponseEntity<LossNotification> updateNotification(
            @PathVariable Long id, @RequestBody LossNotification notification) {
        return ResponseEntity.ok(lossNotificationService.updateNotification(id, notification));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNotification(@PathVariable Long id) {
        lossNotificationService.deleteNotification(id);
        return ResponseEntity.noContent().build();
    }
}
