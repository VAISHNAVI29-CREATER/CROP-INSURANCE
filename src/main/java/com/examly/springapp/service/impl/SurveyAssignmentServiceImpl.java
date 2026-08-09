package com.examly.springapp.service.impl;

import com.examly.springapp.entity.SurveyAssignment;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.repository.SurveyAssignmentRepository;
import com.examly.springapp.service.SurveyAssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class SurveyAssignmentServiceImpl implements SurveyAssignmentService {

    @Autowired
    private SurveyAssignmentRepository surveyAssignmentRepository;

    @Override
    public SurveyAssignment assignSurvey(SurveyAssignment assignment) {
        assignment.setAssignedDate(LocalDate.now());
        assignment.setStatus(SurveyAssignment.AssignmentStatus.ASSIGNED);
        return surveyAssignmentRepository.save(assignment);
    }

    @Override
    public SurveyAssignment getAssignmentById(Long id) {
        return surveyAssignmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Survey assignment not found with id: " + id));
    }

    @Override
    public List<SurveyAssignment> getAssignmentsByNotificationId(Long notificationId) {
        return surveyAssignmentRepository.findByNotificationId(notificationId);
    }

    @Override
    public List<SurveyAssignment> getAllAssignments() {
        return surveyAssignmentRepository.findAll();
    }

    @Override
    public SurveyAssignment submitSurvey(Long id, SurveyAssignment assignment) {
        SurveyAssignment existing = getAssignmentById(id);

        existing.setSurveyDate(LocalDate.now());
        existing.setYieldAssessedKgHa(assignment.getYieldAssessedKgHa());
        existing.setLossAssessedPercentage(assignment.getLossAssessedPercentage());
        existing.setSurveyPhotos(assignment.getSurveyPhotos());
        existing.setStatus(SurveyAssignment.AssignmentStatus.SUBMITTED);

        return surveyAssignmentRepository.save(existing);
    }

    @Override
    public void deleteAssignment(Long id) {
        SurveyAssignment existing = getAssignmentById(id);
        surveyAssignmentRepository.delete(existing);
    }
}
