package com.salonTop.controller;

import com.salonTop.entity.Appointment;
import com.salonTop.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

    @PostMapping("/book")
    public ResponseEntity<Appointment> bookAppointment(@RequestBody Appointment appointment) {
        Appointment booked = appointmentService.bookAppointment(appointment);
        return ResponseEntity.ok(booked);
    }
    @PutMapping("/reschedule/{id}")
    public Appointment rescheduleAppointment(@PathVariable Long id, @RequestBody Appointment updatedAppointment) {
        return appointmentService.rescheduleAppointment(id, updatedAppointment);
    }
}
