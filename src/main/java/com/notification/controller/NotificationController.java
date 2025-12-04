package com.notification.controller;

import com.notification.entity.Notification;
import com.notification.service.NotificationService;
import com.notification.service.NotificationSseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173") // Allow React to connect
public class NotificationController {

    private final NotificationSseService notificationSseService;
    private final NotificationService notificationService;

    @GetMapping("/subscribe/{userId}")
    public SseEmitter subscribe(@PathVariable long userId) {
        return notificationSseService.subscribe(userId);
    }

    @GetMapping
    public List<Notification> getHistory() {
        return notificationService.findNotificationHistory();
    }
}