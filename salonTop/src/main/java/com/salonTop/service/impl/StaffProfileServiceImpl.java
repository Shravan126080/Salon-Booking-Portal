package com.salonTop.service.impl;






import com.salonTop.entity.DTO.StaffProfileRequest;
import com.salonTop.entity.StaffProfile;
import com.salonTop.entity.User;
import com.salonTop.exception.NotFoundException;
import com.salonTop.repository.StaffProfileRepository;
import com.salonTop.repository.UserRepository;
import com.salonTop.service.StaffProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StaffProfileServiceImpl implements StaffProfileService {

    private final StaffProfileRepository staffProfileRepository;
    private final UserRepository userRepository;

    @Override
    public StaffProfile create(StaffProfileRequest req) {
        User u = userRepository.findById(req.getUserId())
                .orElseThrow(() -> new NotFoundException("User not found with id: " + req.getUserId()));
        StaffProfile sp = StaffProfile.builder()
                .user(u)
                .specialization(req.getSpecialization())
                .shift(req.getShift())
                .available(req.getAvailable() == null ? true : req.getAvailable())
                .build();
        return staffProfileRepository.save(sp);
    }

    @Override
    public StaffProfile update(Long id, StaffProfileRequest req) {
        StaffProfile existing = staffProfileRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("StaffProfile not found with id: " + id));
        if (req.getUserId() != null) {
            User u = userRepository.findById(req.getUserId())
                    .orElseThrow(() -> new NotFoundException("User not found with id: " + req.getUserId()));
            existing.setUser(u);
        }
        existing.setSpecialization(req.getSpecialization());
        existing.setShift(req.getShift());
        if (req.getAvailable() != null) existing.setAvailable(req.getAvailable());
        return staffProfileRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        staffProfileRepository.deleteById(id);
    }

    @Override
    public StaffProfile getById(Long id) {
        return staffProfileRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("StaffProfile not found with id: " + id));
    }

    @Override
    public List<StaffProfile> listAll() {
        return staffProfileRepository.findAll();
    }

    @Override
    public List<StaffProfile> listAvailable() {
        return staffProfileRepository.findByAvailableTrue();
    }

    @Override
    public StaffProfile getByUserId(Long userId) {
        return staffProfileRepository.findByUserId(userId)
                .orElseThrow(() -> new NotFoundException("StaffProfile not found for user id: " + userId));
    }
}
