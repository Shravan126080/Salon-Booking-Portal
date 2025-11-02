package com.salonTop.service;


import com.salonTop.entity.DTO.ServiceCategoryRequest;
import com.salonTop.entity.ServiceCategory;


import java.util.List;

public interface ServiceCategoryService {
    ServiceCategory create(ServiceCategoryRequest req);
    ServiceCategory update(Long id, ServiceCategoryRequest req);
    void delete(Long id);
    ServiceCategory getById(Long id);
    List<ServiceCategory> listAll();
}
