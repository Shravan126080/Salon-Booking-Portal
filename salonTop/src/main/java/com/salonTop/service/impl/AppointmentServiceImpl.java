package com.salonTop.service.impl;

import com.salonTop.entity.Appointment;
import com.salonTop.repository.AppointmentRepository;
import com.salonTop.service.AppointmentService;
import com.salonTop.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final EmailService emailService;

    @Override
    public Appointment bookAppointment(Appointment appointment) {
        // Save appointment to DB
        Appointment saved = appointmentRepository.save(appointment);

        // ✅ Format date in "Oct 27, 2025 - 04:30 PM"
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy - hh:mm a");
        String formattedTime = saved.getAppointmentTime().format(formatter);

        // ✅ Email content
        String subject = "Your Salon Appointment is Confirmed 💈";
        String message = String.format("""
                Hello %s,

                Your appointment has been successfully booked!

                🗓 Date & Time: %s
                💇 Stylist: %s
                💆 Service: %s

                Thank you for choosing SalonTop!
                """,
                saved.getCustomerName(),
                formattedTime, // ✅ Use formatted time here
                saved.getStylistName(),
                saved.getServiceName()
        );

        // ✅ Send email
        emailService.sendEmail(saved.getCustomerEmail(), subject, message);

        return saved;
    }

    @Override
    public Appointment rescheduleAppointment(Long appointmentId, Appointment updatedDetails) {
        Optional<Appointment> existingOpt = appointmentRepository.findById(appointmentId);

        if (existingOpt.isEmpty()) {
            throw new RuntimeException("Appointment not found with ID: " + appointmentId);
        }

        Appointment existing = existingOpt.get();
        existing.setAppointmentTime(updatedDetails.getAppointmentTime());
        existing.setStatus("RESCHEDULED");

        Appointment updated = appointmentRepository.save(existing);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy - hh:mm a");
        String formattedTime = updated.getAppointmentTime().format(formatter);

        String subject = "Your Appointment Has Been Rescheduled 🔄";
        String message = String.format("""
                Hello %s,

                Your appointment has been successfully rescheduled!

                🗓 New Date & Time: %s
                💇 Stylist: %s
                💆 Service: %s

                Thank you for staying with SalonTop!
                """,
                updated.getCustomerName(),
                formattedTime,
                updated.getStylistName(),
                updated.getServiceName()
        );

        emailService.sendEmail(updated.getCustomerEmail(), subject, message);
        return updated;
    }
}
