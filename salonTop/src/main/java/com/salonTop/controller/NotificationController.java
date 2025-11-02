package com.salonTop.controller;

import com.salonTop.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    // ✅ 1️⃣ Send Appointment Confirmation Mail
    @PostMapping("/confirm")
    public String sendConfirmation(
            @RequestParam String customerEmail,
            @RequestParam String customerName,
            @RequestParam String serviceName,
            @RequestParam String appointmentTime) {

        notificationService.sendAppointmentConfirmation(customerEmail, customerName, serviceName, appointmentTime);
        return "✅ Confirmation mail sent to " + customerEmail;
    }

    // ✅ 2️⃣ Send Appointment Cancellation Mail
    @PostMapping("/cancel")
    public String sendCancellation(
            @RequestParam String customerEmail,
            @RequestParam String customerName,
            @RequestParam String serviceName,
            @RequestParam String appointmentTime) {

        notificationService.sendAppointmentCancellation(customerEmail, customerName, serviceName, appointmentTime);
        return "❌ Cancellation mail sent to " + customerEmail;
    }

    // ✅ 3️⃣ Send Appointment Reschedule Mail
    @PostMapping("/reschedule")
    public String sendReschedule(
            @RequestParam String customerEmail,
            @RequestParam String customerName,
            @RequestParam String serviceName,
            @RequestParam String appointmentTime) {

        notificationService.sendAppointmentReschedule(customerEmail, customerName, serviceName, appointmentTime);
        return "🔁 Reschedule mail sent to " + customerEmail;
    }
}
