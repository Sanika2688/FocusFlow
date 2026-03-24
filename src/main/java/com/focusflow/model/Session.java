package com.focusflow.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "session")
@IdClass(SessionId.class)
public class Session {

    @Id
    @Column(name = "username", nullable = false, length = 50)
    private String username;

    @Id
    @Column(name = "date", nullable = false)
    private LocalDate date;

    @Column(name = "planned_secs", nullable = false)
    private int plannedSecs;

    @Column(name = "actual_secs", nullable = false)
    private int actualSecs;

    @Column(name = "log_count", nullable = false)
    private int logCount;

    public Session() {}

    public String getUsername()               { return username; }
    public void setUsername(String username)  { this.username = username; }
    public LocalDate getDate()                { return date; }
    public void setDate(LocalDate date)       { this.date = date; }
    public int getPlannedSecs()               { return plannedSecs; }
    public void setPlannedSecs(int s)         { this.plannedSecs = s; }
    public int getActualSecs()                { return actualSecs; }
    public void setActualSecs(int s)          { this.actualSecs = s; }
    public int getLogCount()                  { return logCount; }
    public void setLogCount(int c)            { this.logCount = c; }
}