package com.focusflow.repository;

import com.focusflow.model.Session;
import com.focusflow.model.SessionId;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SessionRepository extends JpaRepository<Session, SessionId> {
    List<Session> findByIdUsername(String username);
}