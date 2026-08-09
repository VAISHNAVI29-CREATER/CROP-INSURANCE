package com.examly.springapp.controller;

import com.examly.springapp.entity.SurveyAssignment;
import com.examly.springapp.service.SurveyAssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/survey-assignments")
public class SurveyAssignmentController {

    @Autowired
    private SurveyAssignmentService surveyAssignmentService;

    // POST /api/survey-assignments
    @PostMapping
    public ResponseEntity<SurveyAssignment> assignSurvey(@RequestBody SurveyAssignment assignment) {
        SurveyAssignment created = surveyAssignmentService.assignSurvey(assignment);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SurveyAssignment> getAssignmentById(@PathVariable Long id) {
        return ResponseEntity.ok(surveyAssignmentService.getAssignmentById(id));
    }

    @GetMapping("/notification/{notificationId}")
    public ResponseEntity<List<SurveyAssignment>> getByNotificationId(@PathVariable Long notificationId) {
        return ResponseEntity.ok(surveyAssignmentService.getAssignmentsByNotificationId(notificationId));
    }

    @GetMapping
    public ResponseEntity<List<SurveyAssignment>> getAllAssignments() {
        return ResponseEntity.ok(surveyAssignmentService.getAllAssignments());
    }

    // PUT /api/survey-assignments/{id}/submit
    @PutMapping("/{id}/submit")
    public ResponseEntity<SurveyAssignment> submitSurvey(
            @PathVariable Long id, @RequestBody SurveyAssignment assignment) {
        return ResponseEntity.ok(surveyAssignmentService.submitSurvey(id, assignment));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAssignment(@PathVariable Long id) {
        surveyAssignmentService.deleteAssignment(id);
        return ResponseEntity.noContent().build();
    }
}
