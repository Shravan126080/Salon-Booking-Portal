package com.salonTop.service;



import com.salonTop.entity.DTO.StaffProfileRequest;
import com.salonTop.entity.StaffProfile;


import java.util.List;

public interface StaffProfileService {
    StaffProfile create(StaffProfileRequest req);
    StaffProfile update(Long id, StaffProfileRequest req);
    void delete(Long id);
    StaffProfile getById(Long id);
    List<StaffProfile> listAll();
    List<StaffProfile> listAvailable();
    StaffProfile getByUserId(Long userId);
}
