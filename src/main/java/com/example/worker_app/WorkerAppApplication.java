package com.example.worker_app;

import com.example.worker_app.application.NotificationOrchestration;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class WorkerAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(WorkerAppApplication.class, args);
    }

    @Bean
    CommandLineRunner run(NotificationOrchestration orchestration) {
        return args -> orchestration.process();
    }

}
