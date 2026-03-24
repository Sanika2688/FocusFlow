package com.focusflow.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "log")
public class Log {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "log_id")
    private Long logId;

    @Column(name = "username", nullable = false, length = 50)
    private String username;

    @Column(name = "date", nullable = false)
    private LocalDate date;

    @Column(name = "planned_secs", nullable = false)
    private int plannedSecs;

    @Column(name = "actual_secs", nullable = false)
    private int actualSecs;

    public Log() {}

    public Long getLogId()                    { return logId; }
    public void setLogId(Long logId)          { this.logId = logId; }
    public String getUsername()               { return username; }
    public void setUsername(String username)  { this.username = username; }
    public LocalDate getDate()                { return date; }
    public void setDate(LocalDate date)       { this.date = date; }
    public int getPlannedSecs()               { return plannedSecs; }
    public void setPlannedSecs(int s)         { this.plannedSecs = s; }
    public int getActualSecs()                { return actualSecs; }
    public void setActualSecs(int s)          { this.actualSecs = s; }
}

