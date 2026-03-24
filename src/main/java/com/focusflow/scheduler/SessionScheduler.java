package com.focusflow.scheduler;

import com.focusflow.service.SessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class SessionScheduler {

    @Autowired
    private SessionService sessionService;

    // Runs every day at midnight
    @Scheduled(cron = "0 0 0 * * *")
    public void aggregateDailySessions() {
        LocalDate yesterday = LocalDate.now().minusDays(1);
        sessionService.aggregateForDate(yesterday);
        System.out.println("Session aggregation complete for: " + yesterday);
    }
}