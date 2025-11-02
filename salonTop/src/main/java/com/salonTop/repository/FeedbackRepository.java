package com.salonTop.repository;


import com.salonTop.entity.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    List<Feedback> findByCustomerIdAndIsActiveTrue(Long customerId);

    List<Feedback> findByIsActiveTrue();
}
