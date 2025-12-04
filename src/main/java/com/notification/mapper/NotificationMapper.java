package com.notification.mapper;

import com.notification.dto.NotificationDto;
import com.notification.entity.Notification;
import org.springframework.stereotype.Component;

@Component
public class NotificationMapper {

    public Notification notificationDtoToNotification(NotificationDto notificationDto){
        Notification notification = new Notification();

        notification.setOrderId(notificationDto.getOrderId());
        notification.setMessage(notificationDto.getMessage());
        notification.setType(notificationDto.getType());

        return notification;
    }
}
