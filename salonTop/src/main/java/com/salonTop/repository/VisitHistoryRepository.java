package com.salonTop.repository;

import com.salonTop.entity.VisitHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface VisitHistoryRepository extends JpaRepository<VisitHistory, Long> {
    List<VisitHistory> findByCustomerId(Long customerId);
    List<VisitHistory> findByVisitTimeBetween(LocalDateTime start, LocalDateTime end);
}
