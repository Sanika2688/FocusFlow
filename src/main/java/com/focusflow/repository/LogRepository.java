package com.focusflow.repository;

import com.focusflow.model.Log;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDate;
import java.util.List;

public interface LogRepository extends JpaRepository<Log, Long> {
    List<Log> findByUsernameAndDate(String username, LocalDate date);

    @Query("SELECT l.username, l.date, SUM(l.durationSeconds) FROM Log l WHERE l.date = :date GROUP BY l.username, l.date")
    List<Object[]> aggregateByDate(LocalDate date);
}