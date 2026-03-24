package com.focusflow.controller;

import com.focusflow.model.Dto;
import com.focusflow.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/logs")
public class LogController {

    @Autowired
    private LogService logService;

    @PostMapping
    public ResponseEntity<String> saveLog(@RequestBody Dto.LogRequest request) {
        logService.saveLog(request);
        return ResponseEntity.ok("Log saved");
    }
}