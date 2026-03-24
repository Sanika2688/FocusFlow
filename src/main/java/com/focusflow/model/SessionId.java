package com.focusflow.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

public class SessionId implements Serializable {

    private String username;
    private LocalDate date;

    public SessionId() {}

    public SessionId(String username, LocalDate date) {
        this.username = username;
        this.date = date;
    }

    public String getUsername()               { return username; }
    public void setUsername(String username)  { this.username = username; }
    public LocalDate getDate()                { return date; }
    public void setDate(LocalDate date)       { this.date = date; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SessionId)) return false;
        SessionId that = (SessionId) o;
        return Objects.equals(username, that.username) && Objects.equals(date, that.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(username, date);
    }
}