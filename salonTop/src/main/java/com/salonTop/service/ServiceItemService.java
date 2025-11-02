package com.salonTop.service;


import com.salonTop.entity.DTO.ServiceItemRequest;
import com.salonTop.entity.ServiceItem;


import java.util.List;

public interface ServiceItemService {
    ServiceItem create(ServiceItemRequest req);
    ServiceItem update(Long id, ServiceItemRequest req);
    void delete(Long id);
    ServiceItem getById(Long id);
    List<ServiceItem> listAll();

}
