package com.salonTop.service.impl;



import com.salonTop.entity.Customer;
import com.salonTop.entity.DTO.VisitHistoryRequest;
import com.salonTop.entity.VisitHistory;
import com.salonTop.exception.NotFoundException;
import com.salonTop.repository.CustomerRepository;
import com.salonTop.repository.VisitHistoryRepository;
import com.salonTop.service.VisitHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VisitHistoryServiceImpl implements VisitHistoryService {

    private final VisitHistoryRepository visitHistoryRepository;
    private final CustomerRepository customerRepository;

    @Override
    public VisitHistory create(VisitHistoryRequest req) {
        Customer customer = customerRepository.findById(req.getCustomerId())
                .orElseThrow(() -> new NotFoundException("Customer not found with id: " + req.getCustomerId()));

        VisitHistory v = VisitHistory.builder()
                .customer(customer)
                .visitTime(req.getVisitTime())
                .notes(req.getNotes())
                .serviceName(req.getServiceName())
                .amountPaid(req.getAmountPaid())
                .build();

        return visitHistoryRepository.save(v);
    }

    @Override
    public List<VisitHistory> listByCustomer(Long customerId) {
        return visitHistoryRepository.findByCustomerId(customerId);
    }



    @Override
    public List<VisitHistory> listAll() {
        return visitHistoryRepository.findAll();
    }
}
