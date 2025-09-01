package com.example.worker_app.application;

import com.example.worker_app.domain.service.NotificationProcessor;
import org.springframework.stereotype.Component;

@Component
public class NotificationOrchestration {

    private final NotificationProcessor processor;

    public NotificationOrchestration(NotificationProcessor processor) {
        this.processor = processor;
    }

    public void process() {
        processor.handle();
    }
}

