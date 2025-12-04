package com.notification.service;

import com.notification.dto.NotificationDto;
import com.notification.entity.Notification;
import com.notification.mapper.NotificationMapper;
import com.notification.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final NotificationMapper notificationMapper;

    public Notification findById(Long id) {
        return notificationRepository.findById(id).orElse(null);
    }

    public List<Notification> findAll() {
        return notificationRepository.findAll();
    }

    public Notification add(NotificationDto notificationDto) {

        Notification notification = notificationMapper.notificationDtoToNotification(notificationDto);

        return notificationRepository.save(notification);
    }

    public List<Notification> findNotificationHistory() {
        return notificationRepository.findAll();
    }

}
