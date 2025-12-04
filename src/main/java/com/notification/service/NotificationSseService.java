package com.notification.service;

import com.notification.dto.NotificationDto;
import com.notification.entity.Notification;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
@RequiredArgsConstructor
public class NotificationSseService {

    private final NotificationService notificationService;
    private long userId;

    // Thread-safe map to store user emitters: UserId -> Emitter
    private final Map<Long, SseEmitter> emitters = new ConcurrentHashMap<>();

    // 1. Method for the client to subscribe
    public SseEmitter subscribe(Long userId) {
        // Timeout: 0 means infinite (or rely on server config), usually set to something like 30min
        SseEmitter emitter = new SseEmitter(Long.MAX_VALUE);

        // Add to map
        emitters.put(userId, emitter);

        // Callbacks to clean up resources
        emitter.onCompletion(() -> emitters.remove(userId));
        emitter.onTimeout(() -> emitters.remove(userId));
        emitter.onError((e) -> emitters.remove(userId));

        this.userId = userId;

        return emitter;
    }

    // 2. Method to send notification to a specific user
    public void sendNotification(NotificationDto notificationData) {
        SseEmitter emitter = emitters.get(userId);

        if (emitter != null) {
            try {

                Notification notif = notificationService.add(notificationData);
                emitter.send(SseEmitter.event()
                        .name("order-created") // Event name client listens to
                        .data(notif));

            } catch (IOException e) {
                emitters.remove(userId); // Remove dead emitter
            }
        }
    }
}
