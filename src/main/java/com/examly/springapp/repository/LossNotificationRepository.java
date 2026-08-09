package com.examly.springapp.repository;

import com.examly.springapp.entity.LossNotification;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LossNotificationRepository extends JpaRepository<LossNotification, Long> {
    List<LossNotification> findByPolicyId(Long policyId);
    List<LossNotification> findByStatus(LossNotification.NotificationStatus status);
}
