package com.salonTop.service;




import com.salonTop.entity.Customer;
import com.salonTop.entity.DTO.CustomerRequest;


import java.util.List;

public interface CustomerService {
    Customer create(CustomerRequest req);
    Customer update(Long id, CustomerRequest req);
    void delete(Long id);
    Customer getById(Long id);
    List<Customer> listAll();
}
