package com.salonTop.service.impl;



import com.salonTop.entity.DTO.ServiceCategoryRequest;
import com.salonTop.entity.ServiceCategory;
import com.salonTop.exception.NotFoundException;
import com.salonTop.repository.ServiceCategoryRepository;
import com.salonTop.service.ServiceCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ServiceCategoryServiceImpl implements ServiceCategoryService {

    private final ServiceCategoryRepository serviceCategoryRepository;

    @Override
    public ServiceCategory create(ServiceCategoryRequest req) {
        ServiceCategory cat = ServiceCategory.builder()
                .name(req.getName())
                .description(req.getDescription())
                .build();
        return serviceCategoryRepository.save(cat);
    }

    @Override
    public ServiceCategory update(Long id, ServiceCategoryRequest req) {
        ServiceCategory existing = serviceCategoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Category not found with id: " + id));
        existing.setName(req.getName());
        existing.setDescription(req.getDescription());
        return serviceCategoryRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        serviceCategoryRepository.deleteById(id);
    }

    @Override
    public ServiceCategory getById(Long id) {
        return serviceCategoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Category not found with id: " + id));
    }

    @Override
    public List<ServiceCategory> listAll() {
        return serviceCategoryRepository.findAll();
    }
}
