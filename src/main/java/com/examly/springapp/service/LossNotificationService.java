package com.examly.springapp.service;

import com.examly.springapp.entity.LossNotification;
import java.util.List;

public interface LossNotificationService {
    LossNotification fileNotification(LossNotification notification);
    LossNotification getNotificationById(Long id);
    List<LossNotification> getNotificationsByPolicyId(Long policyId);
    List<LossNotification> getAllNotifications();
    LossNotification updateNotification(Long id, LossNotification notification);
    void deleteNotification(Long id);
}
