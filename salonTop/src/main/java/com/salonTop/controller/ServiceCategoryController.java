package com.salonTop.controller;



import com.salonTop.entity.DTO.ServiceCategoryRequest;
import com.salonTop.entity.ServiceCategory;
import com.salonTop.service.ServiceCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/service-categories")
@RequiredArgsConstructor
public class ServiceCategoryController {

    private final ServiceCategoryService serviceCategoryService;

    @PostMapping("/AddServices")
    public ResponseEntity<ServiceCategory> create(@RequestBody ServiceCategoryRequest req) {
        return ResponseEntity.ok(serviceCategoryService.create(req));
    }

    @GetMapping("/AllServices")
    public ResponseEntity<List<ServiceCategory>> listAll() {
        return ResponseEntity.ok(serviceCategoryService.listAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceCategory> get(@PathVariable Long id) {
        return ResponseEntity.ok(serviceCategoryService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServiceCategory> update(@PathVariable Long id, @RequestBody ServiceCategoryRequest req) {
        return ResponseEntity.ok(serviceCategoryService.update(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        serviceCategoryService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
