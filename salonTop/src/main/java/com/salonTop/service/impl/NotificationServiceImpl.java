package com.salonTop.service.impl;

import com.salonTop.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    @Override
    public void sendAppointmentConfirmation(String customerEmail, String customerName, String serviceName, String appointmentTime) {
        if (customerEmail == null) return;

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(customerEmail);
        message.setSubject("Appointment Confirmed - Salon CRM");
        message.setText("Hi " + customerName + ",\n\n" +
                "Your appointment for " + serviceName +
                " is confirmed on " + appointmentTime + ".\n\nThank you!");
        message.setFrom(fromEmail);
        mailSender.send(message);
    }

    @Override
    public void sendAppointmentCancellation(String customerEmail, String customerName, String serviceName, String appointmentTime) {
        if (customerEmail == null) return;

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(customerEmail);
        message.setSubject("Appointment Cancelled - Salon CRM");
        message.setText("Hi " + customerName + ",\n\n" +
                "Your appointment for " + serviceName +
                " scheduled on " + appointmentTime +
                " has been cancelled.\n\n- Salon Team");
        message.setFrom(fromEmail);
        mailSender.send(message);
    }

    @Override
    public void sendAppointmentReschedule(String customerEmail, String customerName, String serviceName, String appointmentTime) {
        if (customerEmail == null) return;

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(customerEmail);
        message.setSubject("Appointment Rescheduled - Salon CRM");
        message.setText("Hi " + customerName + ",\n\n" +
                "Your appointment for " + serviceName +
                " has been rescheduled to " + appointmentTime +
                ".\n\n- Salon Team");
        message.setFrom(fromEmail);
        mailSender.send(message);
    }
}
