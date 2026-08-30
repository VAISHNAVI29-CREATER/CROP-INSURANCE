package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.entity.SurveyAssignment;
import com.examly.springapp.service.SurveyAssignmentService;

@RestController
@RequestMapping("/api/survey-assignments")
public class SurveyAssignmentController {

    @Autowired
    private SurveyAssignmentService surveyAssignmentService;

    @PostMapping
    @PreAuthorize("hasAnyRole('INSURANCE_OFFICER', 'ADMIN')")
    public ResponseEntity<SurveyAssignment> assignSurvey(
            @RequestBody SurveyAssignment assignment) {

        SurveyAssignment created =
                surveyAssignmentService.assignSurvey(assignment);

        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('SURVEYOR', 'INSURANCE_OFFICER', 'STATE_OFFICER', 'ADMIN')")
    public ResponseEntity<SurveyAssignment> getAssignmentById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                surveyAssignmentService.getAssignmentById(id));
    }

    @GetMapping("/notification/{notificationId}")
    @PreAuthorize("hasAnyRole('SURVEYOR', 'INSURANCE_OFFICER', 'STATE_OFFICER', 'ADMIN')")
    public ResponseEntity<List<SurveyAssignment>> getByNotificationId(
            @PathVariable Long notificationId) {

        return ResponseEntity.ok(
                surveyAssignmentService
                        .getAssignmentsByNotificationId(notificationId));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('INSURANCE_OFFICER', 'STATE_OFFICER', 'ADMIN')")
    public ResponseEntity<List<SurveyAssignment>> getAllAssignments() {

        return ResponseEntity.ok(
                surveyAssignmentService.getAllAssignments());
    }

    @PutMapping("/{id}/submit")
    @PreAuthorize("hasRole('SURVEYOR')")
    public ResponseEntity<SurveyAssignment> submitSurvey(
            @PathVariable Long id,
            @RequestBody SurveyAssignment assignment) {

        return ResponseEntity.ok(
                surveyAssignmentService.submitSurvey(id, assignment));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteAssignment(
            @PathVariable Long id) {

        surveyAssignmentService.deleteAssignment(id);
        return ResponseEntity.noContent().build();
    }
}