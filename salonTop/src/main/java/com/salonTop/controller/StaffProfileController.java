package com.salonTop.controller;





import com.salonTop.entity.DTO.StaffProfileRequest;
import com.salonTop.entity.StaffProfile;
import com.salonTop.service.StaffProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/staff-profiles")
@RequiredArgsConstructor
public class StaffProfileController {

    private final StaffProfileService staffProfileService;

    @PostMapping("/AddProfile")
    public ResponseEntity<StaffProfile> create(@RequestBody StaffProfileRequest req) {
        return ResponseEntity.ok(staffProfileService.create(req));
    }

    @GetMapping("/{id}")
    public ResponseEntity<StaffProfile> get(@PathVariable Long id) {
        return ResponseEntity.ok(staffProfileService.getById(id));
    }

    @GetMapping("/AllProfiles")
    public ResponseEntity<List<StaffProfile>> list() {
        return ResponseEntity.ok(staffProfileService.listAll());
    }

    @GetMapping("/available")
    public ResponseEntity<List<StaffProfile>> listAvailable() {
        return ResponseEntity.ok(staffProfileService.listAvailable());
    }

    @PutMapping("/{id}")
    public ResponseEntity<StaffProfile> update(@PathVariable Long id, @RequestBody StaffProfileRequest req) {
        return ResponseEntity.ok(staffProfileService.update(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        staffProfileService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
