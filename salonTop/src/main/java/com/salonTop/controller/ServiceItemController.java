package com.salonTop.controller;



import com.salonTop.entity.DTO.ServiceItemRequest;
import com.salonTop.entity.ServiceItem;
import com.salonTop.service.ServiceItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/services")
@RequiredArgsConstructor
public class ServiceItemController {

    private final ServiceItemService serviceItemService;

    @PostMapping("/AddItem")
    public ResponseEntity<ServiceItem> create(@RequestBody ServiceItemRequest req) {
        return ResponseEntity.ok(serviceItemService.create(req));
    }

    @GetMapping("/AllPrice")
    public ResponseEntity<List<ServiceItem>> listAll(){
        return ResponseEntity.ok(serviceItemService.listAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceItem> get(@PathVariable Long id) {
        return ResponseEntity.ok(serviceItemService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServiceItem> update(@PathVariable Long id, @RequestBody ServiceItemRequest req) {
        return ResponseEntity.ok(serviceItemService.update(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        serviceItemService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
