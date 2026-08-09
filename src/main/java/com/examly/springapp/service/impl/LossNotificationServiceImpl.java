package com.examly.springapp.service.impl;

import com.examly.springapp.entity.LossNotification;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.repository.LossNotificationRepository;
import com.examly.springapp.service.LossNotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LossNotificationServiceImpl implements LossNotificationService {

    @Autowired
    private LossNotificationRepository lossNotificationRepository;

    @Override
    public LossNotification fileNotification(LossNotification notification) {
        notification.setStatus(LossNotification.NotificationStatus.SUBMITTED);
        return lossNotificationRepository.save(notification);
    }

    @Override
    public LossNotification getNotificationById(Long id) {
        return lossNotificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Loss notification not found with id: " + id));
    }

    @Override
    public List<LossNotification> getNotificationsByPolicyId(Long policyId) {
        return lossNotificationRepository.findByPolicyId(policyId);
    }

    @Override
    public List<LossNotification> getAllNotifications() {
        return lossNotificationRepository.findAll();
    }

    @Override
    public LossNotification updateNotification(Long id, LossNotification notification) {
        LossNotification existing = getNotificationById(id);

        existing.setLossType(notification.getLossType());
        existing.setAffectedAreaHa(notification.getAffectedAreaHa());
        existing.setLossPercentageEstimate(notification.getLossPercentageEstimate());
        existing.setGeoLat(notification.getGeoLat());
        existing.setGeoLng(notification.getGeoLng());
        existing.setPhotoUrls(notification.getPhotoUrls());
        existing.setStatus(notification.getStatus());

        return lossNotificationRepository.save(existing);
    }

    @Override
    public void deleteNotification(Long id) {
        LossNotification existing = getNotificationById(id);
        lossNotificationRepository.delete(existing);
    }
}
