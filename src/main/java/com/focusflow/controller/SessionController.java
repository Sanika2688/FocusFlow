package com.focusflow.controller;

import com.focusflow.model.Session;
import com.focusflow.service.SessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/sessions")
public class SessionController {

    @Autowired
    private SessionService sessionService;

    @GetMapping("/{username}")
    public ResponseEntity<List<Session>> getSessions(@PathVariable String username) {
        List<Session> sessions = sessionService.getSessionsForUser(username);
        return ResponseEntity.ok(sessions);
    }

    @PostMapping("/aggregate")
    public ResponseEntity<String> triggerAggregation() {
        sessionService.aggregateForDate(LocalDate.now().minusDays(1));
        return ResponseEntity.ok("Aggregation triggered for yesterday");
    }
}