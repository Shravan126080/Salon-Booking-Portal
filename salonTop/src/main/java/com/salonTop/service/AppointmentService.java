package com.salonTop.service;

import com.salonTop.entity.Appointment;

public interface AppointmentService {
    Appointment bookAppointment(Appointment appointment);
    Appointment rescheduleAppointment(Long appointmentId, Appointment updatedDetails);

}
