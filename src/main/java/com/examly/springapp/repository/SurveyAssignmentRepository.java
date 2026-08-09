package com.examly.springapp.repository;

import com.examly.springapp.entity.SurveyAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SurveyAssignmentRepository extends JpaRepository<SurveyAssignment, Long> {
    List<SurveyAssignment> findByNotificationId(Long notificationId);
    List<SurveyAssignment> findBySurveyorId(Long surveyorId);
}
