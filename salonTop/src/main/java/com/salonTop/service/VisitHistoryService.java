package com.salonTop.service;


import com.salonTop.entity.DTO.VisitHistoryRequest;
import com.salonTop.entity.VisitHistory;


import java.time.LocalDate;
import java.util.List;

public interface VisitHistoryService {
    VisitHistory create(VisitHistoryRequest req);
    List<VisitHistory> listByCustomer(Long customerId);

    List<VisitHistory> listAll();
}
