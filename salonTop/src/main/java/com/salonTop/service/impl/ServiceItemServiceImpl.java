package com.salonTop.service.impl;



import com.salonTop.entity.DTO.ServiceItemRequest;
import com.salonTop.entity.ServiceCategory;
import com.salonTop.entity.ServiceItem;
import com.salonTop.exception.NotFoundException;
import com.salonTop.repository.ServiceCategoryRepository;
import com.salonTop.repository.ServiceItemRepository;
import com.salonTop.service.ServiceItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ServiceItemServiceImpl implements ServiceItemService {

    private final ServiceItemRepository serviceItemRepository;
    private final ServiceCategoryRepository categoryRepository;

    @Override
    public ServiceItem create(ServiceItemRequest req) {
        ServiceCategory category = categoryRepository.findById(req.getCategoryId())
                .orElseThrow(() -> new NotFoundException("Category not found with id: " + req.getCategoryId()));

        ServiceItem item = ServiceItem.builder()
                .name(req.getName())
                .description(req.getDescription())
                .durationInMinutes(req.getDurationInMinutes())
                .price(req.getPrice())
                .category(category)
                .build();

        return serviceItemRepository.save(item);
    }

    @Override
    public ServiceItem update(Long id, ServiceItemRequest req) {
        ServiceItem existing = serviceItemRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Service not found with id: " + id));

        existing.setName(req.getName());
        existing.setDescription(req.getDescription());
        existing.setDurationInMinutes(req.getDurationInMinutes());
        existing.setPrice(req.getPrice());

        if (req.getCategoryId() != null) {
            ServiceCategory category = categoryRepository.findById(req.getCategoryId())
                    .orElseThrow(() -> new NotFoundException("Category not found with id: " + req.getCategoryId()));
            existing.setCategory(category);
        }

        return serviceItemRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        serviceItemRepository.deleteById(id);
    }

    @Override
    public ServiceItem getById(Long id) {
        return serviceItemRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Service not found with id: " + id));
    }

    @Override
    public List<ServiceItem> listAll() {
        return serviceItemRepository.findAll();
    }

}
