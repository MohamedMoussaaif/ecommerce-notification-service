package com.notification.rabbit;

import com.notification.dto.NotificationDto;
import com.notification.dto.rabbit.OrderCreatedEvent;
import com.notification.enums.NotificationType;
import com.notification.service.NotificationService;
import com.notification.service.NotificationSseService;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderConsumer {

    private final NotificationSseService notificationSseService;

    @RabbitListener(queues = "order_queue")
    public void receiveOrder(OrderCreatedEvent order) {

        NotificationDto notificationDto = new NotificationDto();
        notificationDto.setOrderId(order.getOrderId());
        notificationDto.setMessage("Order Created Successfully");
        notificationDto.setType(NotificationType.ORDER_CREATED);

        notificationSseService.sendNotification(notificationDto);
    }
}
