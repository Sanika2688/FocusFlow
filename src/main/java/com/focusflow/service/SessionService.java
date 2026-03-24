package com.focusflow.service;

import com.focusflow.model.Session;
import com.focusflow.model.SessionId;
import com.focusflow.repository.LogRepository;
import com.focusflow.repository.SessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class SessionService {

    @Autowired
    private SessionRepository sessionRepository;

    @Autowired
    private LogRepository logRepository;

    public List<Session> getSessionsForUser(String username) {
        return sessionRepository.findByIdUsername(username);
    }

    public void aggregateForDate(LocalDate date) {
        List<Object[]> results = logRepository.aggregateByDate(date);
        for (Object[] row : results) {
            String username = (String) row[0];
            LocalDate logDate = (LocalDate) row[1];
            Long total = (Long) row[2];

            SessionId sessionId = new SessionId(username, logDate);
            Session session = sessionRepository.findById(sessionId)
                .orElse(new Session());
            session.setTotalSeconds(total);
            sessionRepository.save(session);
        }
    }
}