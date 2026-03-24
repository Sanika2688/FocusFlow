package com.focusflow.model;

// ── Auth ────────────────────────────────────────────────────────────────────

public class Dto {

    public static class RegisterRequest {
        public String username;
        public String email;
        public String password;
    }

    public static class LoginRequest {
        public String username;
        public String password;
    }

    public static class AuthResponse {
        public String username;
        public String message;
        public AuthResponse(String username, String message) {
            this.username = username;
            this.message  = message;
        }
    }

    // ── Log ─────────────────────────────────────────────────────────────────

    /** Sent from frontend when a timer is paused / stopped / restarted */
    public static class SaveLogRequest {
        public String username;
        public int    plannedSecs;
        public int    actualSecs;
        /** true  = update the most-recent log for today (unpause scenario)
         *  false = always create a new log entry */
        public boolean update;
    }

    public static class LogResponse {
        public Long   logId;
        public String username;
        public String date;
        public int    plannedSecs;
        public int    actualSecs;
    }

    // ── Session ─────────────────────────────────────────────────────────────

    public static class SessionResponse {
        public String username;
        public String date;
        public int    plannedSecs;
        public int    actualSecs;
        public int    logCount;
    }
}