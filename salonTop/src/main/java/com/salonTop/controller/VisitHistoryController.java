package com.salonTop.controller;



import com.salonTop.entity.DTO.VisitHistoryRequest;
import com.salonTop.entity.VisitHistory;
import com.salonTop.service.VisitHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/visit-history")
@RequiredArgsConstructor
public class VisitHistoryController {

    private final VisitHistoryService visitHistoryService;

    @PostMapping
    public ResponseEntity<VisitHistory> create(@RequestBody VisitHistoryRequest req) {
        return ResponseEntity.ok(visitHistoryService.create(req));
    }

    @GetMapping("/all-history")
    public ResponseEntity<List<VisitHistory>> listAll() {
        return ResponseEntity.ok(visitHistoryService.listAll());
    }

    @GetMapping("/customer/{id}")
    public ResponseEntity<List<VisitHistory>> listByCustomer(@PathVariable Long id) {
        return ResponseEntity.ok(visitHistoryService.listByCustomer(id));
    }


}
