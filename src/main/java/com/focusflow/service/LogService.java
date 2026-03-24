package com.focusflow.service;

import com.focusflow.model.Dto;
import com.focusflow.model.Log;
import com.focusflow.repository.LogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class LogService {

    @Autowired
    private LogRepository logRepository;

    public void saveLog(Dto.LogRequest request) {
        Log log = new Log(
            request.getUsername(),
            LocalDate.now(),
            request.getDurationSeconds(),
            request.getUpdate()
        );
        logRepository.save(log);
    }

    public List<Log> getLogsForUserAndDate(String username, LocalDate date) {
        return logRepository.findByUsernameAndDate(username, date);
    }
}