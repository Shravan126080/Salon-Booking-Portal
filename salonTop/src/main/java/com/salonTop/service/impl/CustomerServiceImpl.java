package com.salonTop.service.impl;




import com.salonTop.entity.Customer;
import com.salonTop.entity.DTO.CustomerRequest;
import com.salonTop.exception.NotFoundException;
import com.salonTop.repository.CustomerRepository;
import com.salonTop.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    @Override
    public Customer create(CustomerRequest req) {
        Customer c = Customer.builder()
                .name(req.getName())
                .email(req.getEmail())
                .phone(req.getPhone())
                .address(req.getAddress())
                .preferredStylist(req.getPreferredStylist())
                .notes(req.getNotes())
                .build();
        return customerRepository.save(c);
    }

    @Override
    public Customer update(Long id, CustomerRequest req) {
        Customer existing = customerRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Customer not found with id: " + id));

        existing.setName(req.getName());
        existing.setEmail(req.getEmail());
        existing.setPhone(req.getPhone());
        existing.setAddress(req.getAddress());
        existing.setPreferredStylist(req.getPreferredStylist());
        existing.setNotes(req.getNotes());

        return customerRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        customerRepository.deleteById(id);
    }

    @Override
    public Customer getById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Customer not found with id: " + id));
    }

    @Override
    public List<Customer> listAll() {
        return customerRepository.findAll();
    }
}
