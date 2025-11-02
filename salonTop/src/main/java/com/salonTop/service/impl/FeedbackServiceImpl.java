package com.salonTop.service.impl;





import com.salonTop.entity.*;
import com.salonTop.entity.DTO.FeedbackRequest;

import com.salonTop.exception.NotFoundException;
import com.salonTop.repository.*;
import com.salonTop.service.FeedbackService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FeedbackServiceImpl implements FeedbackService {

    private final FeedbackRepository feedbackRepository;
    private final AppointmentRepository appointmentRepository;
    private final CustomerRepository customerRepository;
    private final StaffProfileRepository staffProfileRepository;

    @Override
    public Feedback giveFeedback(FeedbackRequest req) {
        Appointment appointment = appointmentRepository.findById(req.getAppointmentId())
                .orElseThrow(() -> new NotFoundException("Appointment not found"));

        Customer customer = customerRepository.findById(req.getCustomerId())
                .orElseThrow(() -> new NotFoundException("Customer not found"));


        Feedback feedback = Feedback.builder()
                .appointment(appointment)
                .customer(customer)
                .rating(req.getRating())
                .comment(req.getComment())
                .build();

        return feedbackRepository.save(feedback);
    }

    @Override
    public List<Feedback> listFeedbacksByCustomer(Long customerId) {
        return feedbackRepository.findByCustomerIdAndIsActiveTrue(customerId);
    }



    @Override
    public List<Feedback> listAllFeedbacks() {
        return feedbackRepository.findAll();
    }


}
