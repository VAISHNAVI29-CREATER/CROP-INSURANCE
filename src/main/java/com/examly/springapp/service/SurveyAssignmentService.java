package com.examly.springapp.service;

import com.examly.springapp.entity.SurveyAssignment;
import java.util.List;

public interface SurveyAssignmentService {
    SurveyAssignment assignSurvey(SurveyAssignment assignment);
    SurveyAssignment getAssignmentById(Long id);
    List<SurveyAssignment> getAssignmentsByNotificationId(Long notificationId);
    List<SurveyAssignment> getAllAssignments();
    SurveyAssignment submitSurvey(Long id, SurveyAssignment assignment);
    void deleteAssignment(Long id);
}
