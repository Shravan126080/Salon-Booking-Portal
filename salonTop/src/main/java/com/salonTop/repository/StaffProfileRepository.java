package com.salonTop.repository;




import com.salonTop.entity.StaffProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StaffProfileRepository extends JpaRepository<StaffProfile, Long> {
    List<StaffProfile> findByAvailableTrue();
    Optional<StaffProfile> findByUserId(Long userId);
}
